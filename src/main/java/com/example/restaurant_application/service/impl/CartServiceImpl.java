package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.dto.*;
import com.example.restaurant_application.entity.*;
import com.example.restaurant_application.exception.ResourceNotFoundException;
import com.example.restaurant_application.repository.*;
import com.example.restaurant_application.service.CartService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    private final CartItemRepository cartItemRepository;

    private final FoodRepository foodRepository;

    private final UserRepository userRepository;

    private User getLoggedInUser() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));
    }

    @Override
    public CartResponse addToCart(CartRequest request) {

    System.out.println("=== ADD TO CART CALLED ===");

    User user = getLoggedInUser();

    System.out.println("User: " + user.getEmail());

    Cart cart = cartRepository.findByUser(user)
            .orElseGet(() -> {
                Cart newCart = Cart.builder()
                        .user(user)
                        .totalPrice(0.0)
                        .build();

                return cartRepository.save(newCart);
            });

    System.out.println("Cart Id: " + cart.getId());

    FoodItem food = foodRepository.findById(request.getFoodId())
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Food not found"));

    System.out.println("Food: " + food.getFoodName());

    CartItem cartItem = CartItem.builder()
            .cart(cart)
            .foodItem(food)
            .quantity(request.getQuantity())
            .price(food.getPrice() * request.getQuantity())
            .build();

    cartItem = cartItemRepository.save(cartItem);

    System.out.println("CartItem Saved Id: " + cartItem.getId());

    double total = cartItemRepository.findByCart(cart)
            .stream()
            .mapToDouble(CartItem::getPrice)
            .sum();

    cart.setTotalPrice(total);

    cartRepository.save(cart);

    return getCart();
}

    @Override
    public CartResponse getCart() {

        User user = getLoggedInUser();

        Cart cart =
                cartRepository.findByUser(user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Cart not found"));

        List<CartItemResponse> items =
                cartItemRepository.findByCart(cart)
                        .stream()
                        .map(item ->
                                CartItemResponse.builder()
                                        .cartItemId(item.getId())
                                        .foodId(item.getFoodItem().getId())
                                        .foodName(item.getFoodItem().getFoodName())
                                        .imageUrl(
                                    "http://localhost:8080/uploads/" +
                                     item.getFoodItem().getImageUrl()
)
                                        .quantity(item.getQuantity())
                                        
                                        .price(item.getPrice())
                                        .build())
                        .toList();

        return CartResponse.builder()
                .cartId(cart.getId())
                .totalPrice(cart.getTotalPrice())
                .items(items)
                .build();
    }

    @Override
    @Transactional
    public void removeItem(Long cartItemId) {

         System.out.println("========== DELETE ITEM ==========");
         System.out.println("Cart Item Id Received : " + cartItemId);

         CartItem cartItem =
            cartItemRepository.findById(cartItemId)
                    .orElseThrow(() -> {
                        System.out.println("Cart Item Not Found In DB");
                        return new ResourceNotFoundException(
                                "Cart item not found");
                    });

         System.out.println("Found Cart Item : " + cartItem.getId());

         Cart cart = cartItem.getCart();

         cartItemRepository.delete(cartItem);

         System.out.println("Deleted Successfully");

         double total =
            cartItemRepository.findByCart(cart)
                    .stream()
                    .mapToDouble(CartItem::getPrice)
                    .sum();

         cart.setTotalPrice(total);

         cartRepository.save(cart);

         System.out.println("Updated Cart Total : " + total);
}

    @Override
    public Double calculateTotal() {

        User user = getLoggedInUser();

        Cart cart =
                cartRepository.findByUser(user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Cart not found"));

        return cartItemRepository.findByCart(cart)
                .stream()
                .mapToDouble(CartItem::getPrice)
                .sum();
    }

    @Override
    public CartResponse updateQuantity(
            Long cartItemId,
            Integer quantity) {

        CartItem cartItem =
                cartItemRepository.findById(cartItemId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Cart item not found"));

        cartItem.setQuantity(quantity);

        cartItem.setPrice(
                cartItem.getFoodItem().getPrice()
                        * quantity);

        cartItemRepository.save(cartItem);

        Cart cart = cartItem.getCart();

        double total =
                cartItemRepository.findByCart(cart)
                        .stream()
                        .mapToDouble(CartItem::getPrice)
                        .sum();

        cart.setTotalPrice(total);

        cartRepository.save(cart);

        return getCart();
    }
}