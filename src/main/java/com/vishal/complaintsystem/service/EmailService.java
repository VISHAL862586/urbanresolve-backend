package com.vishal.complaintsystem.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vishal.complaintsystem.entity.Complaint;

@Service
public class EmailService {

    @Autowired
private BrevoEmailService brevoEmailService;

   

    // ==========================
    // OTP EMAIL
    // ==========================
public void sendOtpEmail(String toEmail, String otp) {

    try {

        String html = """
                <h2>UrbanResolve OTP Verification</h2>
                <p>Your OTP is:</p>
                <h1>%s</h1>
                <p>This OTP is valid for 5 minutes.</p>
                """.formatted(otp);

        brevoEmailService.sendEmail(
                toEmail,
                "UrbanResolve OTP Verification",
                html
        );

        System.out.println("OTP EMAIL SENT");

    } catch (Exception e) {
        e.printStackTrace();
        throw new RuntimeException("Failed to send OTP email", e);
    }
}

    // ==========================
    // COMPLAINT PDF EMAIL
    // ==========================
 public void sendComplaintPdf(String toEmail, Complaint complaint) {
    System.out.println("PDF email temporarily disabled.");
}
}