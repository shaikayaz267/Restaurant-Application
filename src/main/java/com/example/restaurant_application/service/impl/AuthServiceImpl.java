package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.dto.JwtResponse;
import com.example.restaurant_application.dto.LoginRequest;
import com.example.restaurant_application.dto.RegisterRequest;
import com.example.restaurant_application.entity.RefreshToken;
import com.example.restaurant_application.entity.Role;
import com.example.restaurant_application.entity.User;
import com.example.restaurant_application.exception.BadRequestException;
import com.example.restaurant_application.repository.UserRepository;
import com.example.restaurant_application.security.JwtService;
import com.example.restaurant_application.service.AuthService;
import com.example.restaurant_application.service.BlacklistedTokenService;
import com.example.restaurant_application.service.RefreshTokenService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final RefreshTokenService refreshTokenService;

    private final BlacklistedTokenService blacklistedTokenService;

    @Override
    public JwtResponse register(RegisterRequest request) {

        if (!request.getEmail().equals(request.getEmail().toLowerCase())) {

            throw new BadRequestException(
                    "Email must be entered in lowercase only.");
        }

        if (userRepository.existsByEmail(request.getEmail().trim())) {

            throw new BadRequestException(
                    "Email already exists.");
        }

        User user = User.builder()
                .name(request.getName().trim())
                .email(request.getEmail().trim())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);

        String accessToken =
                jwtService.generateAccessToken(savedUser.getEmail());

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(savedUser);

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    @Override
    public JwtResponse login(LoginRequest request) {

        if (!request.getEmail().equals(request.getEmail().toLowerCase())) {

            throw new BadRequestException(
                    "Email must be entered in lowercase only.");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail().trim(),
                        request.getPassword()));

        User user =
                userRepository.findByEmail(request.getEmail().trim())
                        .orElseThrow(() ->
                                new BadRequestException(
                                        "User not found."));

        refreshTokenService.deleteByUser(user);

        String accessToken =
                jwtService.generateAccessToken(user.getEmail());

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(user);

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    @Override
    public JwtResponse refreshToken(String refreshTokenValue) {

        RefreshToken refreshToken =
                refreshTokenService.verifyRefreshToken(
                        refreshTokenValue);

        User user = refreshToken.getUser();

        String accessToken =
                jwtService.generateAccessToken(
                        user.getEmail());

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshTokenValue)
                .tokenType("Bearer")
                .build();
    }

    @Override
    public void logout(
            String authorizationHeader,
            String refreshToken) {

        if (authorizationHeader == null
                || !authorizationHeader.startsWith("Bearer ")) {

            throw new BadRequestException(
                    "Authorization header is missing.");
        }

        String accessToken =
                authorizationHeader.substring(7);

        Date expiryDate =
                jwtService.extractExpiration(accessToken);

        blacklistedTokenService.blacklistToken(
                accessToken,
                expiryDate.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDateTime());

        refreshTokenService.logout(refreshToken);

        SecurityContextHolder.clearContext();
    }
}