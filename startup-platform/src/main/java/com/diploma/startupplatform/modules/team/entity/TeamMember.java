package com.diploma.startupplatform.modules.team.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;

@Entity
@Table(name = "team_members", uniqueConstraints = {
        @UniqueConstraint(name = "uq_team_member_user_startup", columnNames = {"user_id", "startup_id"})
}, indexes = {
        @Index(name = "idx_team_member_startup", columnList = "startup_id"),
        @Index(name = "idx_team_member_user", columnList = "user_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class TeamMember extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "startup_id", nullable = false)
    private Startup startup;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "role_in_team", nullable = false, length = 100)
    private String roleInTeam; // CEO, CTO, CMO, Developer, Designer, va hokazo

    @Column(name = "equity_percentage", precision = 5, scale = 2)
    private BigDecimal equityPercentage;

    @Column(name = "is_founder", nullable = false)
    @Builder.Default
    private Boolean isFounder = false;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "can_manage_tasks", nullable = false)
    @Builder.Default
    private Boolean canManageTasks = true;

    @Column(name = "can_manage_team", nullable = false)
    @Builder.Default
    private Boolean canManageTeam = false;

    @Column(name = "can_manage_finances", nullable = false)
    @Builder.Default
    private Boolean canManageFinances = false;
}
