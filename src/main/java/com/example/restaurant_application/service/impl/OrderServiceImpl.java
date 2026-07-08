package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.dto.ApplyCouponResponse;
import com.example.restaurant_application.dto.CheckoutRequest;
import com.example.restaurant_application.dto.OrderResponse;
import com.example.restaurant_application.entity.*;
import com.example.restaurant_application.exception.ResourceNotFoundException;
import com.example.restaurant_application.repository.*;
import com.example.restaurant_application.service.CouponService;
import com.example.restaurant_application.service.OrderService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderItemRepository orderItemRepository;

    private final CartRepository cartRepository;

    private final CartItemRepository cartItemRepository;

    private final UserRepository userRepository;

    private final CouponService couponService;

    private User getLoggedInUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));
    }

    @Override
    public OrderResponse checkout(
            CheckoutRequest request) {

        User user = getLoggedInUser();

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cart not found"));

        List<CartItem> cartItems =
                cartItemRepository.findByCart(cart);

        if (cartItems.isEmpty()) {

            throw new ResourceNotFoundException(
                    "Cart is empty");
        }

        double cartAmount = cart.getTotalPrice();

        String couponCode = null;

        double discount = 0.0;

        double finalAmount = cartAmount;

        if (request.getCouponCode() != null &&
                !request.getCouponCode().isBlank()) {

            ApplyCouponResponse couponResponse =
                    couponService.applyCoupon(
                            request.getCouponCode(),
                            cartAmount);

            if (!couponResponse.isApplied()) {

                throw new ResourceNotFoundException(
                        couponResponse.getMessage());
            }

            couponCode = couponResponse.getCouponCode();

            discount = couponResponse.getDiscountAmount();

            finalAmount = couponResponse.getFinalAmount();
        }

        Order order = Order.builder()
                .user(user)
                .fullName(request.getFullName())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .pincode(request.getPincode())
                .couponCode(couponCode)
                .discountAmount(discount)
                .totalAmount(cartAmount)
                .finalAmount(finalAmount)
                .status("PLACED")
                .build();

        Order savedOrder =
                orderRepository.save(order);

        for (CartItem cartItem : cartItems) {

            OrderItem orderItem =
                    OrderItem.builder()
                            .order(savedOrder)
                            .foodItem(cartItem.getFoodItem())
                            .quantity(cartItem.getQuantity())
                            .price(cartItem.getPrice())
                            .build();

            orderItemRepository.save(orderItem);
        }

        cartItemRepository.deleteAll(cartItems);

        cart.setTotalPrice(0.0);

        cartRepository.save(cart);

        return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .fullName(savedOrder.getFullName())
                .address(savedOrder.getAddress())
                .city(savedOrder.getCity())
                .state(savedOrder.getState())
                .pincode(savedOrder.getPincode())
                .couponCode(savedOrder.getCouponCode())
                .discountAmount(savedOrder.getDiscountAmount())
                .totalAmount(savedOrder.getTotalAmount())
                .finalAmount(savedOrder.getFinalAmount())
                .status(savedOrder.getStatus())
                .orderedAt(savedOrder.getCreatedAt())
                .build();
    }

    @Override
    public List<OrderResponse> getMyOrders() {

        User user = getLoggedInUser();

        List<Order> orders =
                orderRepository.findByUser(user);

        return orders.stream()
                .map(order ->
                        OrderResponse.builder()
                                .orderId(order.getId())
                                .fullName(order.getFullName())
                                .address(order.getAddress())
                                .city(order.getCity())
                                .state(order.getState())
                                .pincode(order.getPincode())
                                .couponCode(order.getCouponCode())
                                .discountAmount(order.getDiscountAmount())
                                .totalAmount(order.getTotalAmount())
                                .finalAmount(order.getFinalAmount())
                                .status(order.getStatus())
                                .orderedAt(order.getCreatedAt())
                                .build())
                .collect(Collectors.toList());
    }
}