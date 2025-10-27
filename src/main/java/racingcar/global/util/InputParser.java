package racingcar.global.util;

import racingcar.global.exception.UserInputException;

import java.util.Arrays;
import java.util.List;

import static racingcar.global.exception.ErrorCode.BLANK_STRING_INPUT;
import static racingcar.global.exception.ErrorCode.INVALID_TRY_COUNT;

public class InputParser {

    public static final String CAR_NAME_DELIMITER = ",";
    public static final String BLANK_STRING = " ";
    public static final String EMPTY_STRING = "";

    public static List<String> parseCarNames(String input) {
        String trimmedInput = input.replaceAll(BLANK_STRING, EMPTY_STRING);
        validateBlankString(trimmedInput);
        return Arrays.stream(trimmedInput.split(CAR_NAME_DELIMITER)).toList();
    }

    public static int parseTryCount(String input) {
        String trimmedInput = input.replaceAll(BLANK_STRING, EMPTY_STRING);
        validateBlankString(trimmedInput);
        try {
            int tryCount = Integer.parseInt(trimmedInput);
            validateNegativeNumber(tryCount);
            return tryCount;
        } catch (NumberFormatException e) {
            throw new UserInputException(INVALID_TRY_COUNT, trimmedInput);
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
