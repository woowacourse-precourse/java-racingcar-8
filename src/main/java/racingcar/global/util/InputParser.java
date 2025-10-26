package racingcar.global.util;

import racingcar.global.exception.UserInputException;

import java.util.Arrays;
import java.util.List;

import static racingcar.global.exception.ErrorCode.BLANK_STRING_INPUT;

public class InputParser {

    public static final String CAR_NAME_DELIMITER = ",";

    public static List<String> parseCarNames(String input) {
        if (input.isBlank()) {
            throw new UserInputException(BLANK_STRING_INPUT);
        }
        return Arrays.stream(input.split(CAR_NAME_DELIMITER)).toList();
    }
}
