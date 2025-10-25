package racingcar.validation;

import racingcar.message.ExceptionMessage;

public class InputValidator {

    public static void notEmpty(String input) {
        if (input == null || input.isBlank()) {
            ExceptionThrower.illegalArgument(ExceptionMessage.EMPTY_INPUT.getMessage());
        }
    }
}
