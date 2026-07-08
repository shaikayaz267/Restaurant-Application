package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.dto.FoodResponse;
import com.example.restaurant_application.entity.FoodItem;
import com.example.restaurant_application.exception.ResourceNotFoundException;
import com.example.restaurant_application.pagination.PageResponse;
import com.example.restaurant_application.repository.FoodRepository;
import com.example.restaurant_application.service.FoodService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService {

    private final FoodRepository foodRepository;

    @Override
    public PageResponse<FoodResponse> getFoods(

            String category,

            String search,

            int pageNo,

            int pageSize) {

        Pageable pageable =
                PageRequest.of(pageNo, pageSize);

        Page<FoodItem> page;

        boolean hasCategory =
                category != null && !category.isBlank();

        boolean hasSearch =
                search != null && !search.isBlank();

        if (hasCategory && hasSearch) {

            page = foodRepository
                    .findByCategoryAndFoodNameContainingIgnoreCase(
                            category,
                            search,
                            pageable);

        } else if (hasCategory) {

            page = foodRepository
                    .findByCategory(
                            category,
                            pageable);

        } else if (hasSearch) {

            page = foodRepository
                    .findByFoodNameContainingIgnoreCase(
                            search,
                            pageable);

        } else {

            page = foodRepository
                    .findAll(pageable);
        }

        List<FoodResponse> foods =
                page.getContent()
                        .stream()
                        .map(this::mapToResponse)
                        .toList();

        return PageResponse.<FoodResponse>builder()
                .content(foods)
                .pageNo(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }

    @Override
    public FoodResponse getFoodById(Long id) {

        FoodItem foodItem =
                foodRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Food not found with id : " + id));

        return mapToResponse(foodItem);
    }

    private FoodResponse mapToResponse(
            FoodItem foodItem) {

        return FoodResponse.builder()
                .id(foodItem.getId())
                .foodName(foodItem.getFoodName())
                .description(foodItem.getDescription())
                .price(foodItem.getPrice())
                .quantity(foodItem.getQuantity())
                .category(foodItem.getCategory())
                .rating(foodItem.getRating())
                .imageUrl(foodItem.getImageUrl())
                .available(foodItem.getAvailable())
                .build();
    }
}