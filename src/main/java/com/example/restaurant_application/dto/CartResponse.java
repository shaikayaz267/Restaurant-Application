package com.example.restaurant_application.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CartResponse {

    private Long cartId;

    private Double totalPrice;
    

    private List<CartItemResponse> items;
}