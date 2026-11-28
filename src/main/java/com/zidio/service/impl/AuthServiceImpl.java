package com.zidio.service.impl;

import com.zidio.dto.request.AuthRegisterRequest;
import com.zidio.dto.LoginRequest;
import com.zidio.dto.LoginResponse;
import com.zidio.dto.request.ChangePasswordRequest;
import com.zidio.dto.request.ForgotPasswordRequest;
import com.zidio.dto.request.ResetPasswordRequest;
import com.zidio.entity.UserAuth;
import com.zidio.exception.InvalidResetTokenException;
import com.zidio.jwt.JwtService;
import com.zidio.repository.UserAuthRepository;
import com.zidio.service.AuthUserService;
import com.zidio.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthUserService {

    private final UserAuthRepository userAuthRepository;
    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    private final EmailService emailService;
    @Override
    public UserAuth register(AuthRegisterRequest request) {

        if (userAuthRepository.findByUserEmail(request.getUserEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        UserAuth user = UserAuth.builder()
                .userName(request.getUserName())
                .userEmail(request.getUserEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(request.getRole())
                .build();

        return userAuthRepository.save(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        String token = jwtService.generateToken((UserDetails) authentication.getPrincipal());

        return new LoginResponse("Login successful", token);
    }

    @Override
    public List<UserAuth> getAllUser() {
        return userAuthRepository.findAll();
    }

    @Override
    public void forgotPassword(ForgotPasswordRequest request) {
        UserAuth user = userAuthRepository
                .findByUserEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));
        String token = UUID.randomUUID().toString();

        user.setResetToken(token);

        user.setResetTokenExpire(OffsetDateTime.now().plusMinutes(10));
        userAuthRepository.save(user);

        String resetPasswordLink = "http://localhost:8080/api/auth/reset-password?token=" + token;

        emailService.sendResetPasswordLink(user.getUserEmail(), resetPasswordLink);
    }

    @Override
    public void resetPassword(ResetPasswordRequest request) {

        UserAuth user = userAuthRepository.findByResetToken(request.getToken())
                .orElseThrow(() -> new InvalidResetTokenException("Invalid reset token"));

        if (user.getResetTokenExpire() == null || user.getResetTokenExpire().isBefore(OffsetDateTime.now())) {
            throw new InvalidResetTokenException("Reset password link has expired");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));

        user.setResetToken(null);
        user.setResetTokenExpire(null);

        userAuthRepository.save(user);
    }

    @Override
    public void changePassword(ChangePasswordRequest request, String username) {
        UserAuth user = userAuthRepository.findByUserEmail(username).orElseThrow(()-> new RuntimeException("User Not found : "+username));

        if(!passwordEncoder.matches(request.getCurrentPassword(),user.getPassword())){
            throw new RuntimeException("Current password is incorrect");
        }

        if(passwordEncoder.matches(request.getNewPassword(), user.getPassword())){
            throw new RuntimeException("New password must be different from current password");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));

        userAuthRepository.save(user);
    }

}
