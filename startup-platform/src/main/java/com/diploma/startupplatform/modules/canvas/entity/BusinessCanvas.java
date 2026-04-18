package com.diploma.startupplatform.modules.canvas.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

/**
 * Business Model Canvas - 9 blokli strategik biznes modeli.
 */
@Entity
@Table(name = "business_canvases", indexes = {
        @Index(name = "idx_canvas_startup", columnList = "startup_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class BusinessCanvas extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "startup_id", nullable = false, unique = true)
    private Startup startup;

    @Column(name = "key_partners", columnDefinition = "TEXT")
    private String keyPartners;

    @Column(name = "key_activities", columnDefinition = "TEXT")
    private String keyActivities;

    @Column(name = "key_resources", columnDefinition = "TEXT")
    private String keyResources;

    @Column(name = "value_propositions", columnDefinition = "TEXT")
    private String valuePropositions;

    @Column(name = "customer_relationships", columnDefinition = "TEXT")
    private String customerRelationships;

    @Column(name = "channels", columnDefinition = "TEXT")
    private String channels;

    @Column(name = "customer_segments", columnDefinition = "TEXT")
    private String customerSegments;

    @Column(name = "cost_structure", columnDefinition = "TEXT")
    private String costStructure;

    @Column(name = "revenue_streams", columnDefinition = "TEXT")
    private String revenueStreams;

    @Column(name = "version_number")
    @Builder.Default
    private Integer versionNumber = 1;
}
