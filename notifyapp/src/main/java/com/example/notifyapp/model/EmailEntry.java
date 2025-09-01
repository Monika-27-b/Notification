package com.example.notifyapp.model;
import com.example.notifyapp.model.EmailEntry;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
@Getter
@Entity
public class EmailEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email; // column for email address

    public EmailEntry() {}

    public EmailEntry(String email) {
        this.email = email;
    }

}
