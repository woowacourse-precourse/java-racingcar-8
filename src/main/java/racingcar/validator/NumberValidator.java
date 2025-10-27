package racingcar.validator;

import static racingcar.exception.RacingcarException.NOT_INTEGER_INPUT;

public class NumberValidator {
    public static void requireNumber(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_INTEGER_INPUT.getMessage());
        }
    }

    public static void requireGreaterThan(int value, int min, String errorMessage) {
        if (value <= min) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static void requireNotExceed(int value, int max, String errorMessage) {
        if (value > max) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
