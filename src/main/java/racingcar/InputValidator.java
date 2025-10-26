package racingcar;

import java.util.List;

public class InputValidator {

    private static final int MAX_NAME_LENGTH = 5;

    public static void validateCarNames(List<String> names) {
        for (String name : names) {
            validateSingleName(name.trim());
        }
    }

    private static void validateSingleName(String name) {
        if (name.isEmpty() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
        }
    }

    public static void validateAttemptCount(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
