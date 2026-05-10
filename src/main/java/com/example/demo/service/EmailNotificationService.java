package com.example.demo.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService {

    private final JavaMailSender mailSender;

    public EmailNotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("system@siemens-rail.com");
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);
            System.out.println(">>> Real Email sent to Mailtrap for: " + to);
        } catch (Exception e) {
            System.err.println(">>> Error sending email: " + e.getMessage());
            System.out.println("[FALLBACK CONSOLE] To: " + to + " | Subject: " + subject + "\n" + body);
        }
    }
}