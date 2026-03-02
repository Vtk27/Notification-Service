package com.service.notification.dto.request;

import java.util.Map;

import lombok.Data;

@Data
public class NotificationRequest {
    private String userId;
    private String customerName; 
    private String eventType;
    private String referenceId;
    private Map<String, Object> metadata;
}
