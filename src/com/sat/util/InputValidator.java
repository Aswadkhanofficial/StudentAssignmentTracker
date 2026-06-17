package com.sat.util;

public class InputValidator {

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidDate(String date) {
        // Expects format: YYYY-MM-DD
        return date != null && date.matches("\\d{4}-\\d{2}-\\d{2}");
    }

    public static boolean isValidLogin(String username, String password) {
        return isNotEmpty(username) && isNotEmpty(password);
    }
}