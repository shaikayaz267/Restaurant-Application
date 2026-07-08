package com.example.restaurant_application.repository;

import com.example.restaurant_application.entity.FoodItem;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository
        extends JpaRepository<FoodItem, Long> {

    Page<FoodItem> findAll(Pageable pageable);

    Page<FoodItem> findByCategory(
            String category,
            Pageable pageable);

    Page<FoodItem> findByFoodNameContainingIgnoreCase(
            String keyword,
            Pageable pageable);

    Page<FoodItem> findByCategoryAndFoodNameContainingIgnoreCase(
            String category,
            String keyword,
            Pageable pageable);
}