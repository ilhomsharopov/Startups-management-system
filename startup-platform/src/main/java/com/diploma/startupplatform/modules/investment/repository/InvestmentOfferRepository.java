package com.diploma.startupplatform.modules.investment.repository;

import com.diploma.startupplatform.modules.investment.entity.InvestmentOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InvestmentOfferRepository extends JpaRepository<InvestmentOffer, UUID> {
    List<InvestmentOffer> findByFundingRoundId(UUID fundingRoundId);
    List<InvestmentOffer> findByInvestorId(UUID investorId);
    List<InvestmentOffer> findByFundingRoundStartupId(UUID startupId);
}
