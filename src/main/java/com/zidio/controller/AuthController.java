package com.zidio.controller;

import com.zidio.dto.ApiResponse;
import com.zidio.dto.request.AuthRegisterRequest;
import com.zidio.dto.LoginRequest;
import com.zidio.dto.LoginResponse;
import com.zidio.dto.request.ChangePasswordRequest;
import com.zidio.entity.UserAuth;
import com.zidio.service.LogoutService;
import com.zidio.service.impl.AuthServiceImpl;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.zidio.dto.request.ForgotPasswordRequest;
import com.zidio.dto.request.ResetPasswordRequest;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AuthController {
    private final AuthServiceImpl authService;
    private final LogoutService logoutService;
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRegisterRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<UserAuth>>> getAllUser() {
        List<UserAuth> getAllUser = authService.getAllUser();
        ApiResponse<List<UserAuth>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Get All Technical ",
                getAllUser,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        authService.forgotPassword(request);
        return ResponseEntity.ok("Password reset link sent successfully");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> restPassword(@Valid @RequestBody ResetPasswordRequest request){
        authService.resetPassword(request);
        return ResponseEntity.ok("Password reset successfully");
    }

    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(@Valid @RequestBody ChangePasswordRequest request, Authentication authentication){
        authService.changePassword(request, authentication.getName());
        return ResponseEntity.ok("Password changed successfully");
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(@RequestHeader(value = HttpHeaders.AUTHORIZATION,required = false)String authorizationHeader){
        if(authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    Map.of(
                            "success", false,
                            "statusCode", 401,
                            "message", "Missing or invalid Authorization header"
                    ));
        }
        String token = authorizationHeader.substring(7);

        logoutService.logout(token);
        return  ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "statusCode", 200,
                        "message", "Logout successful"
                ));
    }
}
