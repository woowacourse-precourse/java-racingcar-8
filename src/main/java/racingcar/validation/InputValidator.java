package racingcar.validation;

import racingcar.message.ExceptionMessage;

public class InputValidator {

    private final static int MAX_NAME_LENGTH = 5;
    private final static String ALPHANUMERIC_PATTERN = "^[a-zA-Z0-9]+$";

    public static void notEmpty(String input) {
        if (input == null || input.isBlank()) {
            ExceptionThrower.illegalArgument(ExceptionMessage.EMPTY_INPUT.getMessage());
        }
    }

    public static void lengthLimit(String input) {
        if (input.length() > MAX_NAME_LENGTH) {
            ExceptionThrower.illegalArgument(ExceptionMessage.INVALID_NAME_LENGTH.getMessage());
        }
    }

    public static void alphaNumericOnly(String input) {
        if (!input.matches(ALPHANUMERIC_PATTERN)) {
            ExceptionThrower.illegalArgument(ExceptionMessage.INVALID_CHARACTER.getMessage());
        }
    }
}
