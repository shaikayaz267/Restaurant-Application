package com.example.restaurant_application.service.impl;

import com.example.restaurant_application.dto.ApplyCouponResponse;
import com.example.restaurant_application.dto.CouponResponse;
import com.example.restaurant_application.entity.Coupon;
import com.example.restaurant_application.exception.BadRequestException;
import com.example.restaurant_application.repository.CouponRepository;
import com.example.restaurant_application.service.CouponService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;

    @Override
    public List<CouponResponse> getAvailableCoupons() {

        return couponRepository.findByActiveTrue()
                .stream()
                .map(coupon ->
                        CouponResponse.builder()
                                .id(coupon.getId())
                                .code(coupon.getCode())
                                .minimumAmount(coupon.getMinimumAmount())
                                .discountAmount(coupon.getDiscountAmount())
                                .build())
                .toList();
    }

    @Override
    public ApplyCouponResponse applyCoupon(
            String couponCode,
            Double cartAmount) {

        Coupon coupon = couponRepository
                .findByCode(couponCode)
                .orElseThrow(() ->
                        new BadRequestException(
                                "Invalid coupon code."));

        if (!coupon.getActive()) {

            throw new BadRequestException(
                    "Coupon is inactive.");
        }

        if (cartAmount < coupon.getMinimumAmount()) {

            return ApplyCouponResponse.builder()
                    .applied(false)
                    .message(
                            "Coupon " + coupon.getCode()
                                    + " requires a minimum purchase of ₹"
                                    + coupon.getMinimumAmount())
                    .couponCode(coupon.getCode())
                    .cartAmount(cartAmount)
                    .minimumAmount(coupon.getMinimumAmount())
                    .discountAmount(0.0)
                    .finalAmount(cartAmount)
                    .build();
        }

        double finalAmount =
                cartAmount - coupon.getDiscountAmount();

        return ApplyCouponResponse.builder()
                .applied(true)
                .message("Coupon applied successfully.")
                .couponCode(coupon.getCode())
                .cartAmount(cartAmount)
                .minimumAmount(coupon.getMinimumAmount())
                .discountAmount(coupon.getDiscountAmount())
                .finalAmount(finalAmount)
                .build();
    }
}