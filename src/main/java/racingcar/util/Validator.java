package racingcar.util;

import java.util.List;

public class Validator {

    private static final int MAX_NAME_LENGTH = 5;
    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String INVALID_NAME_LENGTH_MESSAGE = "자동차 이름은 5자 이하만 가능합니다.";
    private static final String EMPTY_NAME_MESSAGE = "자동차 이름은 공백일 수 없습니다.";
    private static final String INVALID_TRY_COUNT_MESSAGE = "시도 횟수는 숫자여야 합니다.";
    private static final String NEGATIVE_TRY_COUNT_MESSAGE = "시도 횟수는 1 이상의 양수여야 합니다.";

    private Validator() {
    }

    // 자동차 이름 목록 검증
    public static void validateCarNames(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException(ERROR_PREFIX + EMPTY_NAME_MESSAGE);
        }
        for (String name : carNames) {
            validateNameLength(name);
            validateNameIsBlank(name);
        }
    }

    private static void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(ERROR_PREFIX + INVALID_NAME_LENGTH_MESSAGE);
        }
    }

    private static void validateNameIsBlank(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(ERROR_PREFIX + EMPTY_NAME_MESSAGE);
        }
    }

    // 시도 횟수 검증
    public static void validateTryCount(String tryCountInput) {
        int tryCount = validateIsNumber(tryCountInput);
        validateIsPositive(tryCount);
    }

    private static int validateIsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + INVALID_TRY_COUNT_MESSAGE);
        }
    }

    private static void validateIsPositive(int tryCount) {
        if (tryCount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + NEGATIVE_TRY_COUNT_MESSAGE);
        }
    }
}