package com.example.restaurant_application.controller;

import com.example.restaurant_application.dto.JwtResponse;
import com.example.restaurant_application.dto.LoginRequest;
import com.example.restaurant_application.dto.LogoutRequest;
import com.example.restaurant_application.dto.RegisterRequest;
import com.example.restaurant_application.service.AuthService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<JwtResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return ResponseEntity.ok(
                authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> refreshToken(
            @RequestParam String refreshToken) {

        return ResponseEntity.ok(
                authService.refreshToken(refreshToken));
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(

            @RequestHeader("Authorization")
            String authorizationHeader,

            @Valid
            @RequestBody
            LogoutRequest request) {

        authService.logout(
                authorizationHeader,
                request.getRefreshToken());

        return ResponseEntity.ok(
                "Logged out successfully.");
    }
}