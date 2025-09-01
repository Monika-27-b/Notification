package com.example.notifyapp.repository;

import com.example.notifyapp.model.NotificationForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationFormRepository extends JpaRepository<NotificationForm, Long> {
}
