package com.example.restaurant_application.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class OrderResponse {

    private Long orderId;

    private String fullName;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private String couponCode;

    private Double discountAmount;

    private Double totalAmount;

    private Double finalAmount;

    private String status;

    private LocalDateTime orderedAt;
}