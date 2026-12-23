
package com.communityandengagement.notification.controller;

import com.communityandengagement.notification.dto.CreateNotificationRequest;
import com.communityandengagement.notification.entity.Notification;
import com.communityandengagement.notification.service.NotificationService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public Notification createNotification(
            @RequestBody CreateNotificationRequest request,
            Authentication authentication) {

        request.setUserId(authentication.getName());
        return service.createNotification(request);
    }

    @GetMapping
    public List<Notification> getNotifications(Authentication authentication) {
        return service.getUserNotifications(authentication.getName());
    }

    @GetMapping("/unread")
    public List<Notification> getUnreadNotifications(
            Authentication authentication) {
        return service.getUnreadNotifications(authentication.getName());
    }

    @GetMapping("/unread/count")
    public long getUnreadCount(Authentication authentication) {
        return service.getUnreadCount(authentication.getName());
    }
}
