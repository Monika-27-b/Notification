package com.example.notifyapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    JavaMailSender javaMailSender;

    public void sendEmail(String recipientEmail, String selectedEmailFromForm) {
        // Skip the selected email from form
        if (!recipientEmail.equalsIgnoreCase(selectedEmailFromForm)) {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(recipientEmail);
            message.setSubject("Test Email");
            message.setText("This is a test email");
            javaMailSender.send(message);
        }
    }
}

