package com.zidio.service.impl;

import com.zidio.service.EmailService;
import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender javaMailSender;
    @Override
    public void sendResetPasswordLink(String toEmail, String resetPasswordLink){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Reset Your Password");

        message.setText(
                "Hello,\n\n" +
                        "You requested to reset your password.\n\n" +
                        "Click the link below to reset your password:\n\n" +
                        resetPasswordLink +
                        "\n\n" +
                        "This link will expire in 10 minutes.\n\n" +
                        "If you did not request this password reset, " +
                        "please ignore this email.\n\n" +
                        "Regards,\n" +
                        "Keystone Team"
        );
        javaMailSender.send(message);
    }
}
