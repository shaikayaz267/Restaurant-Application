package com.example.restaurant_application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartItemResponse {

    private Long cartItemId;

    private Long foodId;

    private String foodName;

    private String imageUrl;

    private Integer quantity;

    private Double price;
}