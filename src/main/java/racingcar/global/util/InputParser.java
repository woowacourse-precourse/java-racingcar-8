package racingcar.global.util;

import racingcar.global.exception.UserInputException;

import java.util.Arrays;
import java.util.List;

import static racingcar.global.exception.ErrorCode.BLANK_STRING_INPUT;
import static racingcar.global.exception.ErrorCode.INVALID_TRY_COUNT;

public class InputParser {

    public static final String CAR_NAME_DELIMITER = ",";

    public static List<String> parseCarNames(String input) {
        validateBlankString(input);
        return Arrays.stream(input.split(CAR_NAME_DELIMITER)).toList();
    }

    public static int parseTryCount(String input) {
        validateBlankString(input);
        try {
            int tryCount = Integer.parseInt(input);
            validateNegativeNumber(tryCount);
            return tryCount;
        } catch (NumberFormatException e) {
            throw new UserInputException(INVALID_TRY_COUNT, input);
        }
    }

    public static void validateBlankString(String input) {
        if (input == null || input.isBlank()) {
            throw new UserInputException(BLANK_STRING_INPUT);
        }
    }

    private static void validateNegativeNumber(int number) {
        if (number < 0) {
            throw new UserInputException(INVALID_TRY_COUNT, String.valueOf(number));
        }
    }

}
