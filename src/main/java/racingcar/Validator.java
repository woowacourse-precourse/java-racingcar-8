package racingcar;

import java.util.Arrays;
import java.util.List;

public class Validator {

    private static final String CARNAMES_DELIMITER = ",";
    private static final String CARNAMES_PATTERN = "^[a-z]+$";
    private static final String ATTEMPT_COUNT_PATTERN = "\\d+";
    private static final int ATTEMPT_COUNT_MIN = 1;
    private static final int ATTEMPT_COUNT_MAX = 100;

    public static List<String> validateCarNames(String carNames) {
        validateEmptyOrNull(carNames);
        List<String> carEntry = validateInvalidCharacters(carNames);
        validateCarNamesCount(carEntry);
        validateCarNamesLength(carEntry);
        return carEntry;
    }

    public static int validateAttemptCount(String attemptCount) {
        validateEmptyOrNull(attemptCount);
        validateIsNumeric(attemptCount);
        int count = Integer.parseInt(attemptCount);
        validateAttemptCountRange(count);
        return count;
    }

    private static void validateEmptyOrNull(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                    ExceptionMessage.YOU_NEED_INPUT_VALUES.getExceptionMessage()
            );
        }
    }

    private static List<String> validateInvalidCharacters(String carNames) {
        List<String> carEntry = Arrays.stream(carNames.split(CARNAMES_DELIMITER)).toList();

        if (!carEntry.stream().allMatch(name -> name.matches(CARNAMES_PATTERN))) {
            throw new IllegalArgumentException(
                    ExceptionMessage.INVALID_CARNAMES_PATTERN.getExceptionMessage()
            );
        }

        return carEntry;
    }

    private static void validateCarNamesCount(List<String> carEntry) {
        if (carEntry.size() > 20) {
            throw new IllegalArgumentException(
                    ExceptionMessage.INVALID_CARNAMES_COUNT.getExceptionMessage()
            );
        }
    }

    private static void validateCarNamesLength(List<String> carEntry) {
        if (carEntry.stream().anyMatch(name -> name.length() > 5)) {
            throw new IllegalArgumentException(
                    ExceptionMessage.INVALID_CARNAMES_LENGTH.getExceptionMessage()
            );
        }
    }

    private static void validateIsNumeric(String attemptCount) {
        if (!attemptCount.matches(ATTEMPT_COUNT_PATTERN)) {
            throw new IllegalArgumentException(
                    ExceptionMessage.INVALID_ATTEMPT_COUNT_PATTERN.getExceptionMessage()
            );
        }
    }

    private static void validateAttemptCountRange(int count) {
        if (count > ATTEMPT_COUNT_MAX || count < ATTEMPT_COUNT_MIN) {
            throw new IllegalArgumentException(
                    ExceptionMessage.INVALID_ATTEMPT_COUNT_RANGE.getExceptionMessage()
            );
        }
    }
}
