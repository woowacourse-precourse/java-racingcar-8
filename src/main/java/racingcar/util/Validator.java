package racingcar.util;

import static racingcar.util.ErrorMessage.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {
    private static final int MAX_NAME_LENGTH = 5;

    private Validator() {
    }

    public static int validateTryCount(String tryCountInput) {
        if (tryCountInput == null || tryCountInput.isBlank()) {
            throw new IllegalArgumentException(COUNT_IS_BLANK.getMessage());
        }

        int tryCount;
        try {
            tryCount = Integer.parseInt(tryCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(COUNT_NOT_A_NUMBER.getMessage());
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException(COUNT_NOT_POSITIVE.getMessage());
        }

        return tryCount;
    }

    public static void validateCarName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(NAME_IS_BLANK.getMessage());
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(NAME_TOO_LONG.getMessage());
        }
    }

    public static void validateCarNames(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException(NAMES_LIST_EMPTY.getMessage());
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
            throw new IllegalArgumentException(DUPLICATE_NAME.getMessage());
        }
    }
}
