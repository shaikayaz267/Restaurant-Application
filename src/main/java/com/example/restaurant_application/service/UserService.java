package com.example.restaurant_application.service;

import com.example.restaurant_application.entity.User;

import java.util.List;

public interface UserService {

    long getCustomerCount();

    List<User> getAllCustomers();

    User getCurrentUser();
}