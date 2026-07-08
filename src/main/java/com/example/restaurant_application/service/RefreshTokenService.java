package com.example.restaurant_application.service;

import com.example.restaurant_application.entity.RefreshToken;
import com.example.restaurant_application.entity.User;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(User user);

    RefreshToken verifyRefreshToken(String token);

    void deleteByUser(User user);

    void logout(String refreshToken);
}