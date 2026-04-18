package com.diploma.startupplatform.modules.startup.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.startup.enums.StartupStage;
import com.diploma.startupplatform.modules.startup.enums.StartupStatus;
import com.diploma.startupplatform.modules.startup.enums.Visibility;
import com.diploma.startupplatform.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * Startup loyihasi - platformaning markaziy entity'si.
 * Founder tomonidan yaratiladi, jamoa qo'shiladi, progress kuzatiladi.
 */
@Entity
@Table(name = "startups", indexes = {
        @Index(name = "idx_startup_slug", columnList = "slug", unique = true),
        @Index(name = "idx_startup_founder", columnList = "founder_id"),
        @Index(name = "idx_startup_industry", columnList = "industry"),
        @Index(name = "idx_startup_stage", columnList = "stage"),
        @Index(name = "idx_startup_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class Startup extends BaseEntity {

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, unique = true, length = 200)
    private String slug;

    @Column(length = 300)
    private String tagline; // Qisqa shior

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "cover_image_url", length = 500)
    private String coverImageUrl;

    @Column(name = "website_url", length = 255)
    private String websiteUrl;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Industry industry;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private StartupStage stage = StartupStage.IDEA;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private StartupStatus status = StartupStatus.IN_PROGRESS;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private Visibility visibility = Visibility.PUBLIC;

    @Column(length = 100)
    private String location;

    @Column(name = "founded_year")
    private Integer foundedYear;

    // Jamoa a'zolari soni
    @Column(name = "team_size")
    @Builder.Default
    private Integer teamSize = 1;

    // Traction metrikalari
    @Column(name = "monthly_revenue", precision = 15, scale = 2)
    private BigDecimal monthlyRevenue;

    @Column(name = "monthly_active_users")
    private Integer monthlyActiveUsers;

    @Column(name = "total_funding_raised", precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal totalFundingRaised = BigDecimal.ZERO;

    // Ko'rsatkichlar
    @Column(name = "view_count")
    @Builder.Default
    private Long viewCount = 0L;

    @Column(name = "health_score")
    @Builder.Default
    private Integer healthScore = 0;

    @Column(name = "progress_percentage")
    @Builder.Default
    private Integer progressPercentage = 0;

    // Uzbekistan context
    @Column(name = "it_park_resident")
    @Builder.Default
    private Boolean itParkResident = false;

    @Column(name = "inn_number", length = 20)
    private String innNumber;

    // Founder - asosiy yaratuvchi
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "founder_id", nullable = false)
    private User founder;

    // Teglar
    @ElementCollection
    @CollectionTable(name = "startup_tags", joinColumns = @JoinColumn(name = "startup_id"))
    @Column(name = "tag", length = 50)
    @Builder.Default
    private Set<String> tags = new HashSet<>();

    // Pitch deck URL
    @Column(name = "pitch_deck_url", length = 500)
    private String pitchDeckUrl;

    // Verification
    @Column(name = "verified", nullable = false)
    @Builder.Default
    private Boolean verified = false;

    @Column(name = "featured", nullable = false)
    @Builder.Default
    private Boolean featured = false;
}
