package racingcar.util;

import java.util.Arrays;

public class InputValidator {

    private static final int MAX_NAME_LENGTH = 5;

    public static String[] validateCarNamesInput(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        String[] names = input.split(",", -1);

        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 1대 이상이어야 합니다.");
        }

        for (String name : names) {
            validateSingleName(name.trim());
        }

        return Arrays.stream(names)
                .map(String::trim)
                .toArray(String[]::new);
    }

    private static void validateSingleName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public static int validateTryCount(String input) {
        int tryCount;
        try {
            tryCount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return tryCount;
    }
}