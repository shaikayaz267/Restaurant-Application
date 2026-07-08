package com.example.restaurant_application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CartRequest {

    @NotNull
    private Long foodId;

    @Min(1)
    private Integer quantity;
}