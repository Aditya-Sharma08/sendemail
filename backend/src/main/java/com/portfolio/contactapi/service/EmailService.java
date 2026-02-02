package com.portfolio.contactapi.service;

import com.portfolio.contactapi.dto.ContactRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendMail(ContactRequest request) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("aditya.nitya007@gmail.com");
        message.setSubject("Portfolio Contact Message");

        message.setText(
                "Name: " + request.getName() + "\n" +
                "Email: " + request.getEmail() + "\n\n" +
                request.getMessage()
        );

        mailSender.send(message);
    }
}
