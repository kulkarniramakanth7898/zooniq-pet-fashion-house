package com.zooniq.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AuthDtos {
    public record LoginRequest(
            @NotBlank @Email String email,
            @NotBlank String password
    ) {}

    public record UserInfo(
            Long id,
            String email,
            String fullName,
            String role
    ) {}

    public record AuthResponse(
            String accessToken,
            UserInfo user
    ) {}
}
