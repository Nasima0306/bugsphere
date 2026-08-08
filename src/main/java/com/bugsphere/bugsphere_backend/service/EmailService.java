package com.bugsphere.bugsphere_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendBugAssignedEmail(
            String to,
            String developerName,
            String bugTitle,
            String projectName,
            String priority,
            String severity) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject("🐞 New Bug Assigned - BugSphere");

        message.setText(
                "Hello " + developerName + ",\n\n" +
                        "A new bug has been assigned to you.\n\n" +
                        "Title: " + bugTitle + "\n" +
                        "Project: " + projectName + "\n" +
                        "Priority: " + priority + "\n" +
                        "Severity: " + severity + "\n\n" +
                        "Please log in to BugSphere and start working on it.\n\n" +
                        "Regards,\n" +
                        "BugSphere Team"
        );

        mailSender.send(message);
    }
}