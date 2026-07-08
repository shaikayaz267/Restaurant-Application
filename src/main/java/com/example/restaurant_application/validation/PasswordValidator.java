package com.example.restaurant_application.validation;

public class PasswordValidator {

    private PasswordValidator() {
    }

    public static boolean isValid(String password) {

        return password != null
                && password.matches(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,}$");
    }
}