package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.entity.Role;
import com.example.restaurant_application.entity.User;
import com.example.restaurant_application.repository.UserRepository;
import com.example.restaurant_application.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public long getCustomerCount() {

        return userRepository.countByRole(Role.USER);
    }

    @Override
    public List<User> getAllCustomers() {

    return userRepository.findByRole(Role.USER);
}

    @Override
    public User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }
}