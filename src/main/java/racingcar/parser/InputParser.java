package racingcar.parser;

import racingcar.exception.ApplicationException;
import racingcar.exception.InputException;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    private static final String CAR_NAMES_INPUT_PATTERN = "^([a-zA-Z가-힣]+)(,[a-zA-Z가-힣]+)*$";
    private static final String CAR_NAMES_DELIMITER = ",";

    public static List<String> parseCarNamesToList(String carNames) {
        validateCarNamesPattern(carNames);
        return Arrays.stream(carNames.split(CAR_NAMES_DELIMITER))
                .map(String::trim)
                .toList();
    }

    private static void validateCarNamesPattern(String carNames) {
        if (!carNames.matches(CAR_NAMES_INPUT_PATTERN)) {
            throw new ApplicationException(InputException.INVALID_CAR_NAMES_FORMAT);
        }
    }

    public static int parseRoundNumberToInteger(String roundNumber) {
        try {
            return Integer.parseInt(roundNumber.trim());
        } catch (NumberFormatException e) {
            throw new ApplicationException(InputException.INVALID_ROUND_NUMBER_FORMAT);
        }
    }
}
