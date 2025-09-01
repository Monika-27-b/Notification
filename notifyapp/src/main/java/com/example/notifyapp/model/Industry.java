package com.example.notifyapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Setter;

@Entity
public class Industry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    private String name;

    public Industry() {}

    public Industry(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
}
