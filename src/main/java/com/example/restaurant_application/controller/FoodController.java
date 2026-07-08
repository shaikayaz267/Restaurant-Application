package com.example.restaurant_application.controller;

import com.example.restaurant_application.dto.FoodResponse;
import com.example.restaurant_application.pagination.PageResponse;
import com.example.restaurant_application.service.FoodService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    @GetMapping
    public ResponseEntity<PageResponse<FoodResponse>> getFoods(

            @RequestParam(required = false) String category,

            @RequestParam(required = false) String search,

            @RequestParam(defaultValue = "0") int pageNo,

            @RequestParam(defaultValue = "10") int pageSize) {

        return ResponseEntity.ok(
                foodService.getFoods(
                        category,
                        search,
                        pageNo,
                        pageSize));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodResponse> getFoodById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                foodService.getFoodById(id));
    }
}