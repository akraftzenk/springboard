package com.akraftzenk.springboard.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank(message = "A password is required.")
    private String password;

    private String username;

    private String email;
}
