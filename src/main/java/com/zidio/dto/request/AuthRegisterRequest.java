package com.zidio.dto.request;

import com.zidio.security.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AuthRegisterRequest {
    @NotBlank
    private String userName;

    @NotBlank
    @Email
    private String userEmail;

    @NotBlank
    @Size(min = 6)
    private String password;

    private String phone;

    @NotNull
    private Role role;
}
