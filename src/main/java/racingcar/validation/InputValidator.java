package racingcar.validation;

import java.util.List;

public class InputValidator {

    private final static String NUMERIC_PATTERN = "-?\\d+";

    public static void notEmpty(String input, String message) {
        if (input == null || input.isBlank()) {
            ExceptionThrower.illegalArgument(message);
        }
    }

    public static void lengthLimit(String input, int max_length, String message) {
        if (input.length() > max_length) {
            ExceptionThrower.illegalArgument(message);
        }
    }

    public static void patternMatch(String input, String pattern, String message) {
        if (!input.matches(pattern)) {
            ExceptionThrower.illegalArgument(message);
        }
    }

    public static void minimumCount(List<String> input, int min_count, String message) {
        if (input.size() < min_count) {
            ExceptionThrower.illegalArgument(message);
        }
    }

    public static void numeric(String input, String message) {
        if (!input.matches(NUMERIC_PATTERN)) {
            ExceptionThrower.illegalArgument(message);
        }
    }

    public static void positive(int number, String message) {
        if (number <= 0) {
            ExceptionThrower.illegalArgument(message);
        }
    }

    public static void integerRange(String input, String message) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            ExceptionThrower.illegalArgument(message);
        }
    }
}
