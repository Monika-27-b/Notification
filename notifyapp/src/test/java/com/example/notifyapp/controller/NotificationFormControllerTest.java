package com.example.notifyapp.controller;

import com.example.notifyapp.model.EmailEntry;
import com.example.notifyapp.repository.*;
import com.example.notifyapp.service.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class NotificationFormControllerTest {

    private NotificationFormRepository formRepository;
    private IndustryRepository industryRepository;
    private EmployerRepository employerRepository;
    private EmailEntryRepository emailRepository;
    private SectorRepository sectorRepository;
    private EmailService emailService;
    private NotificationFormController controller;

    @BeforeEach
    void setUp() {
        formRepository = mock(NotificationFormRepository.class);
        industryRepository = mock(IndustryRepository.class);
        employerRepository = mock(EmployerRepository.class);
        emailRepository = mock(EmailEntryRepository.class);
        sectorRepository = mock(SectorRepository.class);
        emailService = mock(EmailService.class);

        controller = new NotificationFormController(
                formRepository,
                industryRepository,
                employerRepository,
                emailRepository,
                sectorRepository
        );
        // Inject EmailService manually
        controller.emailService = emailService;
    }

    @Test
    void testSendNotification_CallsEmailServiceForAllRecipients() {
        // Arrange
        when(emailRepository.findAll()).thenReturn(List.of(
                new EmailEntry("a@example.com"),
                new EmailEntry("b@example.com"),
                new EmailEntry("c@example.com")
        ));

        // Act
        //String response = NotificationFormController. sendNotification("b@example.com");
        String response = controller.sendNotification("b@example.com");

        // Assert
        verify(emailService, times(1)).sendEmail("a@example.com", "b@example.com");
        verify(emailService, times(1)).sendEmail("c@example.com", "b@example.com");
        verify(emailService, never()).sendEmail("b@example.com", "b@example.com");
        assertEquals("Emails sent successfully!", response);
    }

}
