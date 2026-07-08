package com.example.restaurant_application.dto;

import com.example.restaurant_application.validation.ValidState;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CheckoutRequest {

    @NotBlank(message = "Full name is required.")
    private String fullName;

    @NotBlank(message = "Address is required.")
    private String address;

    @NotBlank(message = "City is required.")
    private String city;

    @NotBlank(message = "State is required.")
    @ValidState
    private String state;

    @Pattern(
            regexp = "\\d{6}",
            message = "Pincode must be exactly 6 digits."
    )
    private String pincode;

    private String couponCode;
}