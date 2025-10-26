package racingcar.parse;

import java.util.List;
import racingcar.message.ExceptionMessage;
import racingcar.validation.InputValidator;
import racingcar.validation.TryCountValidator;

public class Parse {

    private final static String DELIMITER = ",";

    public static List<String> splitByDelimiter(String input) {
        return List.of(input.split(DELIMITER));
    }

    public static int parseInt(String input) {
        TryCountValidator.validate(input);
        return Integer.parseInt(input);
    }
}
