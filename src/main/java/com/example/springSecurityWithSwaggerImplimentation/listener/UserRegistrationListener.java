package com.example.springSecurityWithSwaggerImplimentation.listener;

import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl.EmailService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class UserRegistrationListener {


    private final EmailService emailService;

    public UserRegistrationListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @EventListener
    public void handleMailEventListener(User user) {

        System.out.println("Listener triggered for user: " + user.getUsername());

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            System.out.println("User email is empty. Cannot send mail.");
            return;
        }

        String subject = "Welcome to Our App!";
        String body = "Hi " + user.getUsername() + ",\n\nThanks for registering!\n\n- Team";

        // Call EmailService to send email
        emailService.sendMail(user.getEmail(), subject, body);

        System.out.println("Welcome email sent to: " + user.getEmail());
    }
}

