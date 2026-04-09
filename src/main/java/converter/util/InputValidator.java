package converter.util;

public class InputValidator {

    private InputValidator() {
    }

    /**
     * Check 1: Is the string empty or null?
     * @return true when the string is empty
     */
    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    /**
     * Check 2: Can the string be parsed as a number?
     * Accepts both dot and comma as a decimal separator.
     */
    public static boolean isNumeric(String input) {
        if (isEmpty(input)) {
            return false;
        }

        try {
            Double.parseDouble(normalize(input));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check 3: Is the number positive?
     */
    public static boolean isPositive(String input) {
        if (!isNumeric(input)) {
            return false;
        }

        return parseDouble(input) > 0;
    }

    /**
     * Check 4: Does the number stay within the allowed maximum?
     */
    public static boolean isWithinMax(String input, double maxValue) {
        if (!isNumeric(input)) {
            return false;
        }

        return parseDouble(input) <= maxValue;
    }

    public static double parseDouble(String input) {
        return Double.parseDouble(normalize(input));
    }

    private static String normalize(String input) {
        return input.trim().replace(',', '.');
    }
}
