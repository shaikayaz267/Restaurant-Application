package com.example.restaurant_application.controller;

import com.example.restaurant_application.dto.CartRequest;
import com.example.restaurant_application.dto.CartResponse;
import com.example.restaurant_application.dto.UpdateQuantityRequest;
import com.example.restaurant_application.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartResponse> addToCart(
            @RequestBody CartRequest request) {

        return ResponseEntity.ok(
                cartService.addToCart(request));
    }

    @GetMapping
    public ResponseEntity<CartResponse> getCart() {

        return ResponseEntity.ok(
                cartService.getCart());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartResponse> updateQuantity(
        @PathVariable Long id,
        @RequestBody UpdateQuantityRequest request) {

    return ResponseEntity.ok(
            cartService.updateQuantity(
                    id,
                    request.getQuantity()));
}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeItem(
            @PathVariable Long id) {

        cartService.removeItem(id);

        return ResponseEntity.noContent().build();
    }
}