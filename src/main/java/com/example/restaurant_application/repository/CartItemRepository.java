package com.example.restaurant_application.repository;

import com.example.restaurant_application.entity.Cart;
import com.example.restaurant_application.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByCart(Cart cart);
}