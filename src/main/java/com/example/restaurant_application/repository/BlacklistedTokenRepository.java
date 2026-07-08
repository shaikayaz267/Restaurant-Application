package com.example.restaurant_application.repository;

import com.example.restaurant_application.entity.BlacklistedToken;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface BlacklistedTokenRepository
        extends JpaRepository<BlacklistedToken, Long> {

    Optional<BlacklistedToken> findByToken(String token);

    boolean existsByToken(String token);

    void deleteByExpiryDateBefore(
            LocalDateTime expiryDate);
}