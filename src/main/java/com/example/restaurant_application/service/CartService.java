package com.example.restaurant_application.service;

import com.example.restaurant_application.dto.CartRequest;
import com.example.restaurant_application.dto.CartResponse;

public interface CartService {

    CartResponse addToCart(CartRequest request);

    CartResponse getCart();

    void removeItem(Long cartItemId);

    Double calculateTotal();

    CartResponse updateQuantity(
            Long cartItemId,
            Integer quantity);
}