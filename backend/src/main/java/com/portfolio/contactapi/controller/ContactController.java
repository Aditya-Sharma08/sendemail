package com.portfolio.contactapi.controller;

import com.portfolio.contactapi.dto.ApiResponse;
import com.portfolio.contactapi.dto.ContactRequest;
import com.portfolio.contactapi.service.EmailService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:3000", "https://adityaportfolioadi.netlify.app"})
public class ContactController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/contact")
    public ResponseEntity<ApiResponse> sendContactMail(
            @Valid @RequestBody ContactRequest request) {

        emailService.sendMail(request);
        return ResponseEntity.ok(new ApiResponse("Email sent successfully"));
    }
}
