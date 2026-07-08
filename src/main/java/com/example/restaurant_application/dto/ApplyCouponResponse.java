package com.example.restaurant_application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApplyCouponResponse {

    private boolean applied;

    private String message;

    private String couponCode;

    private Double cartAmount;

    private Double minimumAmount;

    private Double discountAmount;

    private Double finalAmount;
}