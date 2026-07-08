package com.example.restaurant_application.util;

import com.example.restaurant_application.dto.FoodResponse;
import com.example.restaurant_application.entity.FoodItem;

public class MapperUtil {

    private MapperUtil() {
    }

    public static FoodResponse mapToFoodResponse(
            FoodItem food) {

        return FoodResponse.builder()
                .id(food.getId())
                .foodName(food.getFoodName())
                .description(food.getDescription())
                .price(food.getPrice())
                .quantity(food.getQuantity())
                .build();
    }
}