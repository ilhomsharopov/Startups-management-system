package com.diploma.startupplatform.modules.investment.dto;

import com.diploma.startupplatform.modules.investment.entity.FundingRound;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class InvestmentDtos {

    @Data
    public static class CreateFundingRoundRequest {
        @NotNull private UUID startupId;
        @NotNull private FundingRound.RoundType roundType;
        @NotNull @DecimalMin("0.0") private BigDecimal targetAmount;
        private BigDecimal valuation;
        @DecimalMin("0.0") @DecimalMax("100.0") private BigDecimal equityOffered;
        private String currency;
        @Size(max = 2000) private String description;
        @Size(max = 2000) private String useOfFunds;
        private LocalDate startDate;
        private LocalDate endDate;
    }

    @Data
    @Builder
    public static class FundingRoundDto {
        private UUID id;
        private UUID startupId;
        private String startupName;
        private FundingRound.RoundType roundType;
        private BigDecimal targetAmount;
        private BigDecimal raisedAmount;
        private Integer raisedPercentage;
        private BigDecimal valuation;
        private BigDecimal equityOffered;
        private String currency;
        private String description;
        private String useOfFunds;
        private LocalDate startDate;
        private LocalDate endDate;
        private FundingRound.RoundStatus status;
        private Integer offersCount;
        private LocalDateTime createdAt;
    }

    @Data
    public static class CreateOfferRequest {
        @NotNull private UUID fundingRoundId;
        @NotNull @DecimalMin("0.0") private BigDecimal amount;
        @DecimalMin("0.0") @DecimalMax("100.0") private BigDecimal equityRequested;
        private BigDecimal proposedValuation;
        @Size(max = 2000) private String message;
    }

    @Data
    @Builder
    public static class OfferDto {
        private UUID id;
        private UUID fundingRoundId;
        private UUID startupId;
        private String startupName;
        private UUID investorId;
        private String investorName;
        private String investorAvatarUrl;
        private BigDecimal amount;
        private BigDecimal equityRequested;
        private BigDecimal proposedValuation;
        private String message;
        private com.diploma.startupplatform.modules.investment.entity.InvestmentOffer.OfferStatus status;
        private String responseMessage;
        private LocalDateTime createdAt;
    }

    @Data
    public static class RespondOfferRequest {
        @NotNull private com.diploma.startupplatform.modules.investment.entity.InvestmentOffer.OfferStatus status;
        @Size(max = 2000) private String responseMessage;
    }
}
