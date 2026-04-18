package com.diploma.startupplatform.modules.task.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;

@Entity
@Table(name = "milestones", indexes = {
        @Index(name = "idx_milestone_startup", columnList = "startup_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class Milestone extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "target_date")
    private LocalDate targetDate;

    @Column(name = "achieved_date")
    private LocalDate achievedDate;

    @Column(name = "is_achieved", nullable = false)
    @Builder.Default
    private Boolean isAchieved = false;

    @Column(name = "progress_percentage")
    @Builder.Default
    private Integer progressPercentage = 0;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "startup_id", nullable = false)
    private Startup startup;
}
