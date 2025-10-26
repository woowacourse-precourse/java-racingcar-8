package racingcar.parse;

import java.util.List;
import racingcar.message.ExceptionMessage;
import racingcar.validation.InputValidator;

public class Parse {

    private final static String DELIMITER = ",";

    public static List<String> splitByDelimiter(String input) {
        return List.of(input.split(DELIMITER));
    }

    public static int parseInt(String input) {
        InputValidator.notEmpty(input, ExceptionMessage.EMPTY_INPUT.getMessage());
        InputValidator.numeric(input, ExceptionMessage.NOT_NUMERIC_INPUT.getMessage());
        InputValidator.integerRange(input, ExceptionMessage.INTEGER_OVERFLOW.getMessage());

        int number = Integer.parseInt(input);
        InputValidator.positive(number, ExceptionMessage.NOT_POSITIVE.getMessage());
    }
}
