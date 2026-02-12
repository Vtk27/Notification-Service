package com.service.notification.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.service.notification.dto.request.NotificationRequest;
import com.service.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
    
    private final NotificationService service;

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody NotificationRequest request){

        UUID id = service.createNotification(request);
        return ResponseEntity.accepted()
                .body(Map.of(
                        "notificationId", id,
                        "status", "PENDING"
                ));
    }
}
