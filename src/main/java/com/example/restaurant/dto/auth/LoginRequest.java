package com.example.restaurant.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Login Request DTO
 * 
 * Used for user login.
 * Contains only username and password (no age needed).
 */
@Getter
@Setter
public class LoginRequest {
    
    @NotBlank(message = "username.required")
    @Size(min = 3, max = 50, message = "username.size")
    private String username;

    @NotBlank(message = "password.required")
    @Size(min = 5, message = "password.min.size")
    private String password;
}

