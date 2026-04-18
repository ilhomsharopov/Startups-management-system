package com.diploma.startupplatform.modules.notification.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "notifications", indexes = {
        @Index(name = "idx_notification_user", columnList = "user_id"),
        @Index(name = "idx_notification_is_read", columnList = "is_read")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class Notification extends BaseEntity {

    public enum NotificationType {
        TEAM_INVITATION,
        TASK_ASSIGNED,
        TASK_COMPLETED,
        TASK_DUE_SOON,
        INVESTMENT_OFFER_RECEIVED,
        INVESTMENT_OFFER_RESPONDED,
        FUNDING_ROUND_OPENED,
        IDEA_LIKED,
        IDEA_CLAIMED,
        MENTION,
        SYSTEM
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private NotificationType type;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String body;

    @Column(name = "link_url", length = 500)
    private String linkUrl;

    @Column(name = "is_read", nullable = false)
    @Builder.Default
    private Boolean isRead = false;
}
