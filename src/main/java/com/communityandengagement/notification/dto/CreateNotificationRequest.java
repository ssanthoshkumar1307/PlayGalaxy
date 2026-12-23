package com.communityandengagement.notification.dto;

public class CreateNotificationRequest {

    private String userId;
    private String title;
    private String message;
    private String notificationType;
    private String targetType;
    private String targetId;

    public CreateNotificationRequest() {}

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getNotificationType() { return notificationType; }
    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public String getTargetType() { return targetType; }
    public void setTargetType(String targetType) {
        this.targetType = targetType;
    }

    public String getTargetId() { return targetId; }
    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }
}