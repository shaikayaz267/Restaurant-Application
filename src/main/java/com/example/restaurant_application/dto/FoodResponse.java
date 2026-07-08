package com.example.restaurant_application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FoodResponse {

    private Long id;

    private String foodName;

    private String description;

    private Double price;

    private Integer quantity;

    private String category;

    private Double rating;

    private String imageUrl;

    private Boolean available;
}