package com.diploma.startupplatform.modules.notification.dto;

import com.diploma.startupplatform.modules.notification.entity.Notification;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class NotificationDto {
    private UUID id;
    private Notification.NotificationType type;
    private String title;
    private String body;
    private String linkUrl;
    private Boolean isRead;
    private LocalDateTime createdAt;
}
