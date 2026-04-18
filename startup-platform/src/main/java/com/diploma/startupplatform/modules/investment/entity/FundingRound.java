package com.diploma.startupplatform.modules.investment.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "funding_rounds", indexes = {
        @Index(name = "idx_funding_startup", columnList = "startup_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class FundingRound extends BaseEntity {

    public enum RoundType {
        PRE_SEED, SEED, SERIES_A, SERIES_B, SERIES_C, BRIDGE, GRANT, OTHER
    }

    public enum RoundStatus {
        OPEN, CLOSED, CANCELLED
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "startup_id", nullable = false)
    private Startup startup;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private RoundType roundType;

    @Column(name = "target_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal targetAmount;

    @Column(name = "raised_amount", precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal raisedAmount = BigDecimal.ZERO;

    @Column(precision = 15, scale = 2)
    private BigDecimal valuation;

    @Column(name = "equity_offered", precision = 5, scale = 2)
    private BigDecimal equityOffered;

    @Column(length = 10)
    @Builder.Default
    private String currency = "USD";

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "use_of_funds", columnDefinition = "TEXT")
    private String useOfFunds;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private RoundStatus status = RoundStatus.OPEN;
}
