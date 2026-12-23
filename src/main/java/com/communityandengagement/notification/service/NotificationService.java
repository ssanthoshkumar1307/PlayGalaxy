package com.communityandengagement.notification.service;

import com.communityandengagement.notification.dto.CreateNotificationRequest;
import com.communityandengagement.notification.entity.Notification;
import com.communityandengagement.notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification createNotification(CreateNotificationRequest request) {
        Notification notification = new Notification();

        notification.setUserId(request.getUserId());
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setNotificationType(request.getNotificationType());
        notification.setTargetType(request.getTargetType());
        notification.setTargetId(request.getTargetId());
        notification.setRead(false);
        notification.setCreatedAt(Instant.now());

        return repository.save(notification);
    }

    public List<Notification> getUserNotifications(String userId) {
        return repository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<Notification> getUnreadNotifications(String userId) {
        return repository.findByUserIdAndReadFalse(userId);
    }

    public long getUnreadCount(String userId) {
        return repository.countByUserIdAndReadFalse(userId);
    }

    public Notification markAsRead(String id) {
        Notification notification = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        notification.setRead(true);
        return repository.save(notification);
    }

    public void deleteNotification(String id) {
        repository.deleteById(id);
    }
}