package com.diploma.startupplatform.modules.team.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "team_invitations", indexes = {
        @Index(name = "idx_invitation_email", columnList = "email"),
        @Index(name = "idx_invitation_startup", columnList = "startup_id"),
        @Index(name = "idx_invitation_token", columnList = "token", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class TeamInvitation extends BaseEntity {

    public enum Status {PENDING, ACCEPTED, DECLINED, EXPIRED}

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "startup_id", nullable = false)
    private Startup startup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invited_by_id")
    private User invitedBy;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(name = "proposed_role", nullable = false, length = 100)
    private String proposedRole;

    @Column(length = 500)
    private String message;

    @Column(nullable = false, unique = true, length = 100)
    private String token;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private Status status = Status.PENDING;
}
