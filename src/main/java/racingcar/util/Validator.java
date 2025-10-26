package racingcar.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {
    private static final int MAX_NAME_LENGTH = 5;

    private Validator() {
    }

    public static int validateTryCount(String tryCountInput) {
        if (tryCountInput == null || tryCountInput.isBlank()) {
            throw new IllegalArgumentException("시도 횟수를 입력해야 합니다.");
        }

        int tryCount;
        try {
            tryCount = Integer.parseInt(tryCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return tryCount;
    }

    public static void validateCarName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public static void validateCarNames(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 한 개 이상 입력되어야 합니다.");
        }
        validateCarNamesNoDuplicates(carNames);
    }

    private static void validateCarNamesNoDuplicates(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>();
        for (String name : carNames) {
            checkAndAddName(name, uniqueNames);
        }
    }

    private static void checkAndAddName(String name, Set<String> uniqueNames) {
        String trimmedName = name.trim();
        if (!uniqueNames.add(trimmedName)) {
            throw new IllegalArgumentException("중복된 자동차 이름이 있습니다.");
        }
    }
}
