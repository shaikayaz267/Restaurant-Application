package com.example.restaurant_application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CouponResponse {

    private Long id;

    private String code;

    private Double minimumAmount;

    private Double discountAmount;

    private Boolean active;
}