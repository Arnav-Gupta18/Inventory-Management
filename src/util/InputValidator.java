package util;

public class InputValidator {
    private InputValidator() {
    }

    public static int parsePositiveInt(String value, String fieldName) {
        try {
            int parsedValue = Integer.parseInt(value.trim());
            if (parsedValue < 0) {
                throw new IllegalArgumentException(fieldName + " cannot be negative.");
            }
            return parsedValue;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a valid integer.");
        }
    }

    public static double parsePositiveDouble(String value, String fieldName) {
        try {
            double parsedValue = Double.parseDouble(value.trim());
            if (parsedValue < 0) {
                throw new IllegalArgumentException(fieldName + " cannot be negative.");
            }
            return parsedValue;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a valid number.");
        }
    }

    public static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }
}
