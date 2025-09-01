package com.example.notifyapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class EmailServiceTest {

    private JavaMailSender javaMailSender;
    private EmailService emailService;

    @BeforeEach
    void setUp() {
        javaMailSender = mock(JavaMailSender.class);
        emailService = new EmailService();
        // Inject the mock
        emailService = new EmailService();
        emailService = spy(emailService);
        emailService.javaMailSender = javaMailSender; // Directly setting since field is package-private
    }

    @Test
    void testSendEmail_SendsMessageWhenRecipientIsNotSelected() {
        String recipientEmail = "test@example.com";
        String selectedEmailFromForm = "other@example.com";

        emailService.sendEmail(recipientEmail, selectedEmailFromForm);

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(javaMailSender, times(1)).send(messageCaptor.capture());

        SimpleMailMessage sentMessage = messageCaptor.getValue();
        assertEquals(recipientEmail, sentMessage.getTo()[0]);
        assertEquals("Test Email", sentMessage.getSubject());
        assertEquals("This is a test email", sentMessage.getText());
    }

    @Test
    void testSendEmail_DoesNotSendWhenRecipientIsSelected() {
        String recipientEmail = "same@example.com";
        String selectedEmailFromForm = "same@example.com";

        emailService.sendEmail(recipientEmail, selectedEmailFromForm);

        verify(javaMailSender, never()).send(any(SimpleMailMessage.class));
    }
}
