package com.example.restaurant_application.service;

import com.example.restaurant_application.dto.JwtResponse;
import com.example.restaurant_application.dto.LoginRequest;
import com.example.restaurant_application.dto.RegisterRequest;

public interface AuthService {

    JwtResponse register(RegisterRequest request);

    JwtResponse login(LoginRequest request);

    JwtResponse refreshToken(String refreshToken);

    void logout(
            String authorizationHeader,
            String refreshToken);
}