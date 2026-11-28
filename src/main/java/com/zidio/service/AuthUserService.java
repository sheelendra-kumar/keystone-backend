package com.zidio.service;

import com.zidio.dto.request.AuthRegisterRequest;
import com.zidio.dto.LoginRequest;
import com.zidio.dto.LoginResponse;
import com.zidio.dto.request.ChangePasswordRequest;
import com.zidio.dto.request.ForgotPasswordRequest;
import com.zidio.dto.request.ResetPasswordRequest;
import com.zidio.entity.UserAuth;

import java.util.List;

public interface AuthUserService {
    UserAuth register(AuthRegisterRequest request);
    LoginResponse login(LoginRequest request);
    List<UserAuth> getAllUser();
    void forgotPassword(ForgotPasswordRequest request);
    void resetPassword(ResetPasswordRequest request);
    void changePassword(ChangePasswordRequest request, String username);
}
