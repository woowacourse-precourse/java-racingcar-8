package racingcar.util;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.regex.Pattern;

public class Validator {
    private static final int MIN_CAR_QUANTITY = 2;
    private static final int MAX_CAR_QUANTITY = 10;
    private static final int MAX_CAR_NAME_LENGTH = 5;

    // 숫자, 영문자, 완성형 한글만 허용
    private static final Pattern CAR_NAME_PATTERN = Pattern.compile("^[0-9a-zA-Z가-힣]+$");
    private static final Pattern ATTEMPT_COUNT_PATTERN = Pattern.compile("^(10|[1-9])$");

    private Validator() {
    }

    public static void validateCarNames(List<String> parsedCarNames) {
        validateCarNameQty(parsedCarNames);
        validateEmptyCarName(parsedCarNames);
        validateCarNameLength(parsedCarNames);
        validateUsedChars(parsedCarNames);
        validateOverlap(parsedCarNames);
    }

    private static void validateCarNameQty(List<String> input) {
        if (input.size() < MIN_CAR_QUANTITY || input.size() > MAX_CAR_QUANTITY) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_QUANTITY_OF_NAMES);
        }
    }

    private static void validateEmptyCarName(List<String> input) {
        if (input.contains("")) {
            throw new IllegalArgumentException(ExceptionMessage.EMPTY_NAME_NOT_ALLOWED);
        }
    }

    private static void validateCarNameLength(List<String> input) {
        for (String carName : input) {
            if (carName.length() > MAX_CAR_NAME_LENGTH) {
                throw new IllegalArgumentException(ExceptionMessage.NAME_LENGTH_EXCEEDED);
            }
        }
    }

    private static void validateUsedChars(List<String> input) {
        for (String carName : input) {
            if (!CAR_NAME_PATTERN.matcher(carName).matches()) {
                throw new IllegalArgumentException(ExceptionMessage.INVALID_NAME_FORMAT);
            }
        }
    }

    private static void validateOverlap(List<String> input) {
        Set<String> carNameSet = new HashSet<>(input);
        if (input.size() != carNameSet.size()) {
            throw new IllegalArgumentException(ExceptionMessage.OVERLAP_NAME_NOT_ALLOWED);
        }
    }

    public static void validateAttemptCount(String attemptCount) {
        if (!ATTEMPT_COUNT_PATTERN.matcher(attemptCount).matches()) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_NUMBER_OF_ATTEMPTS);
        }
    }
}
