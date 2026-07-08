package com.example.restaurant_application.service;

import com.example.restaurant_application.dto.CheckoutRequest;
import com.example.restaurant_application.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse checkout(
            CheckoutRequest request);

    List<OrderResponse> getMyOrders();
}