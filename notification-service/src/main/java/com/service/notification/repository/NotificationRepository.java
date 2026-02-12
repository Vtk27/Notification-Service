package com.service.notification.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.service.notification.dao.Notification;

public interface NotificationRepository extends JpaRepository<Notification, UUID>{
    
}
