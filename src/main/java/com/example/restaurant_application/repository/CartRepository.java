package com.example.restaurant_application.repository;

import com.example.restaurant_application.entity.Cart;
import com.example.restaurant_application.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUser(User user);
}