package com.example.notifyapp.repository;

import com.example.notifyapp.model.EmailEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailEntryRepository extends JpaRepository<EmailEntry, Long> {
}
