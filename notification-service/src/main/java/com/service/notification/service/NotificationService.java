package com.service.notification.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.service.notification.dao.Notification;
import com.service.notification.dao.UserPreference;
import com.service.notification.dto.request.NotificationRequest;
import com.service.notification.event.NotificationEvent;
import com.service.notification.repository.NotificationRepository;
import com.service.notification.repository.UserPreferenceRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final UserPreferenceRepository preferenceRepository;
    private final NotificationRepository notificationRepository;
    private final NotificationEventProducer producer;

    public UUID createNotification(NotificationRequest request){
        UserPreference preference = preferenceRepository
                .findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!preference.isEmailEnabled()) {
            throw new RuntimeException("Email disabled for user");
        }
        Notification notification = new Notification();
        notification.setUserId(request.getUserId());
        notification.setEventType(request.getEventType());
        notification.setReferenceId(request.getReferenceId());
        notification.setStatus("PENDING");
        notification.setCreatedAt(LocalDateTime.now());

        Notification saved = notificationRepository.save(notification); 
        System.out.println("Saved Notification: " + saved.toString());
        NotificationEvent event = new NotificationEvent(
                notification.getNotificationId(),
                preference.getEmail(),
                request.getCustomerName(),
                request.getEventType(),
                request.getReferenceId(),
                request.getMetadata()
        );
        producer.send(event);
        return notification.getNotificationId();
    }
}
