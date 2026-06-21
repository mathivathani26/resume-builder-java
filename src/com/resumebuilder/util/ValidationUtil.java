package com.resumebuilder.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$");

    private static final Pattern PHONE_PATTERN =
        Pattern.compile("^[6-9]\\d{9}$");

    private static final Pattern URL_PATTERN =
        Pattern.compile("^(https?://)?(www\\.)?[-a-zA-Z0-9@:%._+~#=]{1,256}\\.[a-zA-Z]{2,}(/.*)?$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    public static boolean isValidUrl(String url) {
        return url == null || url.isEmpty() || URL_PATTERN.matcher(url.trim()).matches();
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidCGPA(String cgpa) {
        try {
            double val = Double.parseDouble(cgpa.trim());
            return val >= 0 && val <= 10;
        } catch (NumberFormatException e) {
            // Could be percentage
            try {
                double val = Double.parseDouble(cgpa.replace("%", "").trim());
                return val >= 0 && val <= 100;
            } catch (NumberFormatException e2) {
                return false;
            }
        }
    }

    public static boolean isValidYear(String year) {
        try {
            int y = Integer.parseInt(year.trim());
            return y >= 1990 && y <= 2035;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean isValidUsername(String username) {
        return username != null && username.trim().length() >= 3 &&
               username.matches("[a-zA-Z0-9_]+");
    }

    public static String sanitize(String input) {
        if (input == null) return "";
        return input.trim().replaceAll("<", "&lt;").replaceAll(">", "&gt;");
    }
}
