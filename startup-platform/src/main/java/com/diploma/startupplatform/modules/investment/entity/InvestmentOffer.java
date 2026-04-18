package com.diploma.startupplatform.modules.investment.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;

@Entity
@Table(name = "investment_offers", indexes = {
        @Index(name = "idx_offer_round", columnList = "funding_round_id"),
        @Index(name = "idx_offer_investor", columnList = "investor_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class InvestmentOffer extends BaseEntity {

    public enum OfferStatus {
        PENDING,     // Yuborilgan, javob kutilmoqda
        UNDER_REVIEW,  // Ko'rib chiqilmoqda
        NEGOTIATING,   // Muzokaralar
        ACCEPTED,    // Qabul qilingan
        REJECTED,    // Rad qilingan
        WITHDRAWN    // Investor o'zi olgan
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "funding_round_id", nullable = false)
    private FundingRound fundingRound;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "investor_id", nullable = false)
    private User investor;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "equity_requested", precision = 5, scale = 2)
    private BigDecimal equityRequested;

    @Column(name = "proposed_valuation", precision = 15, scale = 2)
    private BigDecimal proposedValuation;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private OfferStatus status = OfferStatus.PENDING;

    @Column(name = "response_message", columnDefinition = "TEXT")
    private String responseMessage;
}
