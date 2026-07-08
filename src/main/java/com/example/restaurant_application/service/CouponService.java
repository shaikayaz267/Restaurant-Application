package com.example.restaurant_application.service;

import com.example.restaurant_application.dto.ApplyCouponResponse;
import com.example.restaurant_application.dto.CouponResponse;

import java.util.List;

public interface CouponService {

    List<CouponResponse> getAvailableCoupons();

    ApplyCouponResponse applyCoupon(
            String couponCode,
            Double cartAmount);
}