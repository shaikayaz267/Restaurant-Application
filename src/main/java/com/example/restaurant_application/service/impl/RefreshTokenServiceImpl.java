package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.entity.RefreshToken;
import com.example.restaurant_application.entity.User;
import com.example.restaurant_application.exception.BadRequestException;
import com.example.restaurant_application.repository.RefreshTokenRepository;
import com.example.restaurant_application.service.RefreshTokenService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenServiceImpl
        implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public RefreshToken createRefreshToken(User user) {

        RefreshToken refreshToken =
                RefreshToken.builder()
                        .token(UUID.randomUUID().toString())
                        .expiryDate(
                                LocalDateTime.now().plusDays(7))
                        .user(user)
                        .build();

        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    public RefreshToken verifyRefreshToken(String token) {

        RefreshToken refreshToken =
                refreshTokenRepository.findByToken(token)
                        .orElseThrow(() ->
                                new BadRequestException(
                                        "Invalid refresh token."));

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {

            refreshTokenRepository.delete(refreshToken);

            throw new BadRequestException(
                    "Refresh token expired.");
        }

        return refreshToken;
    }

    @Override
    public void deleteByUser(User user) {

        refreshTokenRepository.deleteByUser(user);
    }

    @Override
    public void logout(String refreshToken) {

        RefreshToken token =
                verifyRefreshToken(refreshToken);

        refreshTokenRepository.delete(token);
    }
}