package com.example.restaurant_application.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = StateValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidState {

    String message() default "Invalid state name.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}