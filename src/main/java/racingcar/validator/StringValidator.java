package racingcar.validator;

import static racingcar.exception.RacingcarException.BLANK_INPUT;

public class StringValidator {
    public static void requireNonBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(BLANK_INPUT.getMessage());
        }
    }

    public static void requireNonBlank(String input, String errorMessage) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
