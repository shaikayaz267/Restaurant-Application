package com.example.restaurant_application.controller;

import com.example.restaurant_application.dto.CouponResponse;
import com.example.restaurant_application.service.CouponService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @GetMapping
    public ResponseEntity<List<CouponResponse>> getCoupons() {

        return ResponseEntity.ok(
                couponService.getAvailableCoupons());
    }
}