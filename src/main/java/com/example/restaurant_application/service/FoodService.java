package com.example.restaurant_application.service;

import com.example.restaurant_application.dto.FoodResponse;
import com.example.restaurant_application.pagination.PageResponse;

public interface FoodService {

    PageResponse<FoodResponse> getFoods(

            String category,

            String search,

            int pageNo,

            int pageSize);

    FoodResponse getFoodById(Long id);
}