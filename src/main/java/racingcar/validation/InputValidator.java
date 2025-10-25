package racingcar.validation;

import racingcar.message.ExceptionMessage;

public class InputValidator {

    public static void notEmpty(String input) {
        if (input == null || input.isBlank()) {
            ExceptionThrower.illegalArgument(ExceptionMessage.EMPTY_INPUT.getMessage());
        }
    }

    public static void lengthLimit(String input) {
        if (input.length() > 5) {
            ExceptionThrower.illegalArgument(ExceptionMessage.INVALID_NAME_LENGTH.getMessage());
        }
    }
}
