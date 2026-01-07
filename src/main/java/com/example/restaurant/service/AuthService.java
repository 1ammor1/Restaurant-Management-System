package com.example.restaurant.service;

import com.example.restaurant.dto.auth.AuthResponse;
import com.example.restaurant.dto.auth.LoginRequest;
import com.example.restaurant.dto.auth.RegisterRequest;
import org.springframework.http.ResponseEntity;

public interface AuthService {

    ResponseEntity<AuthResponse> register(RegisterRequest request);

    ResponseEntity<AuthResponse> login(LoginRequest request);
}


