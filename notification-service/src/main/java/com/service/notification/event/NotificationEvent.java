package com.service.notification.event;

import java.util.Map;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationEvent {
    private UUID notificationId;
    private String userEmail;
    private String customerName;
    private String eventType;
    private String referenceId;
    private Map<String, Object> metadata;
}
