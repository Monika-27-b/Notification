package com.example.notifyapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class NotificationForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Sector MyCoID cannot be blank")
    private String sectorMycoid;

    @NotBlank(message = "Industry MyCoID cannot be blank")
    private String industryMycoid;

    @NotBlank(message = "Employer MyCoID cannot be blank")
    private String employerMycoid;

    @NotBlank(message = "Recipient email cannot be blank")
    private String email;

    public NotificationForm() {}

    public NotificationForm(String name, String sectorMycoid, String industryMycoid, String employerMycoid, String email) {
        this.name = name;
        this.sectorMycoid = sectorMycoid;
        this.industryMycoid = industryMycoid;
        this.employerMycoid = employerMycoid;
        this.email = email;
    }
}
