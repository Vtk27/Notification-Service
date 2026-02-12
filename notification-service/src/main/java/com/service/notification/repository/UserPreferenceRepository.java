package com.service.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.service.notification.dao.UserPreference;

public interface UserPreferenceRepository extends JpaRepository<UserPreference, String> {
    
}
