package com.example.restaurant_application.validation;

import com.example.restaurant_application.entity.Role;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RoleValidator
        implements ConstraintValidator<ValidRole, Role> {

    @Override
    public boolean isValid(
            Role role,
            ConstraintValidatorContext context) {

        if (role == null) {
            return false;
        }

        return role == Role.USER;
    }
}