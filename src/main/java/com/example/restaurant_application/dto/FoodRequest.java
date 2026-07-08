package com.example.restaurant_application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FoodRequest {

    @NotBlank
    private String foodName;

    private String description;

    @NotNull
    private Double price;

    @Min(1)
    private Integer quantity;
}