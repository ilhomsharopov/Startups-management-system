package com.diploma.startupplatform.modules.investment.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.investment.dto.InvestmentDtos.*;
import com.diploma.startupplatform.modules.investment.entity.FundingRound;
import com.diploma.startupplatform.modules.investment.entity.InvestmentOffer;
import com.diploma.startupplatform.modules.investment.repository.FundingRoundRepository;
import com.diploma.startupplatform.modules.investment.repository.InvestmentOfferRepository;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.startup.repository.StartupRepository;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvestmentService {

    private final FundingRoundRepository roundRepository;
    private final InvestmentOfferRepository offerRepository;
    private final StartupRepository startupRepository;
    private final UserService userService;

    @Transactional
    public FundingRoundDto createRound(CreateFundingRoundRequest request) {
        Startup startup = startupRepository.findById(request.getStartupId())
                .orElseThrow(() -> BusinessException.notFound("Startup"));

        User currentUser = userService.getCurrentUserEntity();
        if (!startup.getFounder().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Faqat founder funding round yarata oladi");
        }

        FundingRound round = FundingRound.builder()
                .startup(startup)
                .roundType(request.getRoundType())
                .targetAmount(request.getTargetAmount())
                .valuation(request.getValuation())
                .equityOffered(request.getEquityOffered())
                .currency(request.getCurrency() != null ? request.getCurrency() : "USD")
                .description(request.getDescription())
                .useOfFunds(request.getUseOfFunds())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .status(FundingRound.RoundStatus.OPEN)
                .raisedAmount(BigDecimal.ZERO)
                .build();

        return toRoundDto(roundRepository.save(round));
    }

    @Transactional(readOnly = true)
    public List<FundingRoundDto> getStartupRounds(UUID startupId) {
        return roundRepository.findByStartupIdOrderByCreatedAtDesc(startupId).stream()
                .map(this::toRoundDto)
                .toList();
    }

    @Transactional
    public OfferDto submitOffer(CreateOfferRequest request) {
        FundingRound round = roundRepository.findById(request.getFundingRoundId())
                .orElseThrow(() -> BusinessException.notFound("Funding round"));

        if (round.getStatus() != FundingRound.RoundStatus.OPEN) {
            throw BusinessException.badRequest("Bu raund ochiq emas");
        }

        User investor = userService.getCurrentUserEntity();

        InvestmentOffer offer = InvestmentOffer.builder()
                .fundingRound(round)
                .investor(investor)
                .amount(request.getAmount())
                .equityRequested(request.getEquityRequested())
                .proposedValuation(request.getProposedValuation())
                .message(request.getMessage())
                .status(InvestmentOffer.OfferStatus.PENDING)
                .build();

        return toOfferDto(offerRepository.save(offer));
    }

    @Transactional(readOnly = true)
    public List<OfferDto> getRoundOffers(UUID roundId) {
        return offerRepository.findByFundingRoundId(roundId).stream()
                .map(this::toOfferDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OfferDto> getMyOffers() {
        User currentUser = userService.getCurrentUserEntity();
        return offerRepository.findByInvestorId(currentUser.getId()).stream()
                .map(this::toOfferDto)
                .toList();
    }

    @Transactional
    public OfferDto respondToOffer(UUID offerId, RespondOfferRequest request) {
        InvestmentOffer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> BusinessException.notFound("Offer"));

        User currentUser = userService.getCurrentUserEntity();
        Startup startup = offer.getFundingRound().getStartup();
        if (!startup.getFounder().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Faqat founder javob bera oladi");
        }

        offer.setStatus(request.getStatus());
        offer.setResponseMessage(request.getResponseMessage());

        // Agar ACCEPTED bo'lsa - raund yangilansin
        if (request.getStatus() == InvestmentOffer.OfferStatus.ACCEPTED) {
            FundingRound round = offer.getFundingRound();
            BigDecimal newRaised = round.getRaisedAmount().add(offer.getAmount());
            round.setRaisedAmount(newRaised);
            roundRepository.save(round);

            // Startup umumiy fundingini ham yangilash
            BigDecimal currentTotal = startup.getTotalFundingRaised() == null ? BigDecimal.ZERO : startup.getTotalFundingRaised();
            startup.setTotalFundingRaised(currentTotal.add(offer.getAmount()));
            startupRepository.save(startup);
        }

        return toOfferDto(offerRepository.save(offer));
    }

    // ==================== Mappers ====================

    private FundingRoundDto toRoundDto(FundingRound r) {
        int raisedPercentage = 0;
        if (r.getTargetAmount() != null && r.getTargetAmount().compareTo(BigDecimal.ZERO) > 0) {
            raisedPercentage = r.getRaisedAmount()
                    .multiply(BigDecimal.valueOf(100))
                    .divide(r.getTargetAmount(), 0, RoundingMode.HALF_UP)
                    .intValue();
        }

        return FundingRoundDto.builder()
                .id(r.getId())
                .startupId(r.getStartup().getId())
                .startupName(r.getStartup().getName())
                .roundType(r.getRoundType())
                .targetAmount(r.getTargetAmount())
                .raisedAmount(r.getRaisedAmount())
                .raisedPercentage(raisedPercentage)
                .valuation(r.getValuation())
                .equityOffered(r.getEquityOffered())
                .currency(r.getCurrency())
                .description(r.getDescription())
                .useOfFunds(r.getUseOfFunds())
                .startDate(r.getStartDate())
                .endDate(r.getEndDate())
                .status(r.getStatus())
                .offersCount(offerRepository.findByFundingRoundId(r.getId()).size())
                .createdAt(r.getCreatedAt())
                .build();
    }

    private OfferDto toOfferDto(InvestmentOffer o) {
        return OfferDto.builder()
                .id(o.getId())
                .fundingRoundId(o.getFundingRound().getId())
                .startupId(o.getFundingRound().getStartup().getId())
                .startupName(o.getFundingRound().getStartup().getName())
                .investorId(o.getInvestor().getId())
                .investorName(o.getInvestor().getFullName())
                .investorAvatarUrl(o.getInvestor().getAvatarUrl())
                .amount(o.getAmount())
                .equityRequested(o.getEquityRequested())
                .proposedValuation(o.getProposedValuation())
                .message(o.getMessage())
                .status(o.getStatus())
                .responseMessage(o.getResponseMessage())
                .createdAt(o.getCreatedAt())
                .build();
    }
}
