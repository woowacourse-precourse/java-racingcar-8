package racingcar.validator;

import java.util.List;

public class InputValidator {

    private static final int MIN_CAR_COUNT = 2;
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_ROUND_COUNT = 1;

    public static void validateCarNames(List<String> names) {
        validateNotNull(names);
        validateNotEmpty(names);
        validateMinimumCarCount(names);
        validateEachName(names);
    }

    private static void validateNotNull(List<String> names) {
        if (names == null) {
            throw new IllegalArgumentException("자동차 이름 목록이 null입니다.");
        }
    }

    private static void validateNotEmpty(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 목록이 비어있습니다.");
        }
    }

    private static void validateMinimumCarCount(List<String> names) {
        if (names.size() < MIN_CAR_COUNT) {
            throw new IllegalArgumentException("자동차는 최소 " + MIN_CAR_COUNT + "대 이상이어야 합니다.");
        }
    }

    private static void validateEachName(List<String> names) {
        for (String name : names) {
            validateNameNotBlank(name);
            validateNameLength(name);
        }
    }

    private static void validateNameNotBlank(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
    }

    private static void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 " + MAX_NAME_LENGTH + "자 이하여야 합니다.");
        }
    }

    public static int validateAndParseRoundCount(String input) {
        validateIsNumeric(input);
        int count = Integer.parseInt(input);
        validateRoundCount(count);
        return count;
    }

    private static void validateIsNumeric(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }

        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수 숫자여야 합니다.");
        }
    }

    public static void validateRoundCount(int count) {
        if (count < MIN_ROUND_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 " + MIN_ROUND_COUNT + " 이상이어야 합니다.");
        }
    }
}