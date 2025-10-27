package racingcar.validation;

import racingcar.message.ExceptionMessage;

public class TryCountValidator {

    public static void validate(String input) {
        InputValidator.notEmpty(input, ExceptionMessage.EMPTY_INPUT.getMessage());
        InputValidator.numeric(input, ExceptionMessage.NOT_NUMERIC_INPUT.getMessage());
        InputValidator.integerRange(input, ExceptionMessage.INTEGER_OVERFLOW.getMessage());
        InputValidator.positive(Integer.parseInt(input), ExceptionMessage.NOT_POSITIVE.getMessage());
    }
}
