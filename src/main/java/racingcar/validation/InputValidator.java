package racingcar.validation;

import java.util.List;

public class InputValidator {

    public static void notEmpty(String input, String message) {
        if (input == null || input.isBlank()) {
            ExceptionThrower.illegalArgument(message);
        }
    }

    public static void notEmpty(List<String> input, String message) {
        if (input == null || input.isEmpty()) {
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
}
