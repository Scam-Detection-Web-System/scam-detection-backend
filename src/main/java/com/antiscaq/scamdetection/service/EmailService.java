package com.antiscaq.scamdetection.service;

public interface EmailService {
    void sendOtpEmail(String toEmail, String otp);
}
