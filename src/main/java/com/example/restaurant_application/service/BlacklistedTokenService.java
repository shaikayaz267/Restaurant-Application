package com.example.restaurant_application.service;

import java.time.LocalDateTime;

public interface BlacklistedTokenService {

    void blacklistToken(
            String token,
            LocalDateTime expiryDate);

    boolean isBlacklisted(
            String token);

    void removeExpiredTokens();
}