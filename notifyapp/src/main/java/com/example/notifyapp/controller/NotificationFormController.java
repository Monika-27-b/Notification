package com.example.notifyapp.controller;

import com.example.notifyapp.model.*;
import com.example.notifyapp.repository.*;
import com.example.notifyapp.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/forms")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class NotificationFormController {

    private final NotificationFormRepository formRepository;
    private final IndustryRepository industryRepository;
    private final EmployerRepository employerRepository;
    private final EmailEntryRepository emailRepository;
    private final SectorRepository sectorRepository;


    // Email
    @Autowired
    EmailService emailService;

    @PostMapping("/send-notification")
    public String sendNotification(@RequestParam String selectedEmailFromForm) {
        List<String> recipientList = emailRepository.findAll()
                .stream()
                .map(EmailEntry::getEmail)
                .filter(email -> !email.equalsIgnoreCase(selectedEmailFromForm)) // skip sender
                .collect(Collectors.toList());

        recipientList.forEach(email -> {
            emailService.sendEmail(email, selectedEmailFromForm);
        });

        return "Emails sent successfully!";
    }




    public NotificationFormController(
            NotificationFormRepository formRepository,
            IndustryRepository industryRepository,
            EmployerRepository employerRepository,
            EmailEntryRepository emailRepository,
            SectorRepository sectorRepository
    ) {
        this.formRepository = formRepository;
        this.industryRepository = industryRepository;
        this.employerRepository = employerRepository;
        this.emailRepository = emailRepository;
        this.sectorRepository = sectorRepository;
    }

    // Save form
    /*@PostMapping
    public NotificationForm saveForm(@RequestBody NotificationForm form) {
        return formRepository.save(form);
    }*/

    @PostMapping
    public NotificationForm saveForm(@RequestBody NotificationForm form) {
        // Save the form data to the database
        NotificationForm savedForm = formRepository.save(form);

        // Get the email chosen in the form
        String selectedEmail = form.getEmail();

        // Fetch all emails except the selected one
        List<String> recipientEmails = emailRepository.findAll()
                .stream()
                .map(EmailEntry::getEmail)
                .filter(email -> !email.equalsIgnoreCase(selectedEmail))
                .collect(Collectors.toList());

        // Send notifications to the remaining recipients
        recipientEmails.forEach(email -> {
            emailService.sendEmail(email, selectedEmail);
        });

        return savedForm;
    }



    // Get all forms
    @GetMapping
    public List<NotificationForm> getAllForms() {
        return formRepository.findAll();
    }

    // Dropdown endpoints from DB
    @GetMapping("/industries")
    public List<String> getIndustries() {
        return industryRepository.findAll()
                .stream().map(Industry::getName).collect(Collectors.toList());
    }

    @GetMapping("/employers")
    public List<String> getEmployers() {
        return employerRepository.findAll()
                .stream().map(Employer::getName).collect(Collectors.toList());
    }

    @GetMapping("/emails")
    public List<String> getEmails() {
        return emailRepository.findAll()
                .stream().map(EmailEntry::getEmail).collect(Collectors.toList());
    }

    @GetMapping("/sectors")
    public List<String> getSectors() {
        return sectorRepository.findAll()
                .stream().map(Sector::getName).collect(Collectors.toList());
    }
}
