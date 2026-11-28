package com.zidio.service;

public interface EmailService {
void sendResetPasswordLink(String toEmail, String resetPasswordLink);
}
