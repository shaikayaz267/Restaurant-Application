package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.entity.BlacklistedToken;
import com.example.restaurant_application.repository.BlacklistedTokenRepository;
import com.example.restaurant_application.service.BlacklistedTokenService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class BlacklistedTokenServiceImpl
        implements BlacklistedTokenService {

    private final BlacklistedTokenRepository
            blacklistedTokenRepository;

    @Override
    public void blacklistToken(
            String token,
            LocalDateTime expiryDate) {

        if (blacklistedTokenRepository.existsByToken(token)) {
            return;
        }

        BlacklistedToken blacklistedToken =
                BlacklistedToken.builder()
                        .token(token)
                        .expiryDate(expiryDate)
                        .build();

        blacklistedTokenRepository.save(
                blacklistedToken);
    }

    @Override
    public boolean isBlacklisted(
            String token) {

        return blacklistedTokenRepository
                .existsByToken(token);
    }

    @Override
    public void removeExpiredTokens() {

        blacklistedTokenRepository
                .deleteByExpiryDateBefore(
                        LocalDateTime.now());
    }
}