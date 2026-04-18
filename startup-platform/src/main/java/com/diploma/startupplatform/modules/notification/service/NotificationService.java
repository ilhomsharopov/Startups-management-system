package com.diploma.startupplatform.modules.notification.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.notification.dto.NotificationDto;
import com.diploma.startupplatform.modules.notification.entity.Notification;
import com.diploma.startupplatform.modules.notification.repository.NotificationRepository;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserService userService;

    @Transactional
    public void create(User user, Notification.NotificationType type, String title, String body, String linkUrl) {
        Notification notification = Notification.builder()
                .user(user)
                .type(type)
                .title(title)
                .body(body)
                .linkUrl(linkUrl)
                .isRead(false)
                .build();
        notificationRepository.save(notification);
    }

    @Transactional(readOnly = true)
    public Page<NotificationDto> list(Pageable pageable) {
        User currentUser = userService.getCurrentUserEntity();
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(currentUser.getId(), pageable)
                .map(this::toDto);
    }

    @Transactional(readOnly = true)
    public long getUnreadCount() {
        User currentUser = userService.getCurrentUserEntity();
        return notificationRepository.countByUserIdAndIsReadFalse(currentUser.getId());
    }

    @Transactional
    public void markAsRead(UUID id) {
        Notification n = notificationRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Notification"));
        User currentUser = userService.getCurrentUserEntity();
        if (!n.getUser().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Ruxsat yo'q");
        }
        n.setIsRead(true);
        notificationRepository.save(n);
    }

    @Transactional
    public void markAllAsRead() {
        User currentUser = userService.getCurrentUserEntity();
        notificationRepository.markAllAsRead(currentUser.getId());
    }

    private NotificationDto toDto(Notification n) {
        return NotificationDto.builder()
                .id(n.getId())
                .type(n.getType())
                .title(n.getTitle())
                .body(n.getBody())
                .linkUrl(n.getLinkUrl())
                .isRead(n.getIsRead())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
