package racingcar.io.input;

import static racingcar.exception.ExceptionMessage.INPUT_NAME_IS_EMPTY;
import static racingcar.exception.ExceptionMessage.INPUT_ROUND_COUNT_IS_INVALID;
import static racingcar.exception.ExceptionMessage.INPUT_TRIES_IS_EMPTY;
import static racingcar.exception.ExceptionMessage.INVALID_CAR_NAME;
import static racingcar.exception.ExceptionMessage.TRY_COUNT_FORMAT;

import java.util.List;

public class InputValidator {

    public static final int VALID_TRY = 1;

    private InputValidator() {
    }

    public static void validateNames(List<String> names) {
        validateNameListIsNullOrEmpty(names);
        for (String n : names) {
            String trimmedName = n.trim();
            validateIsValidName(trimmedName);
        }
    }

    public static int validateTries(String raw) {
        validateTriesIsNullOrEmpty(raw);
        try {
            int v = Integer.parseInt(raw.trim());
            validateTriesIsValid(v);
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INPUT_ROUND_COUNT_IS_INVALID);
        }
    }

    private static void validateNameListIsNullOrEmpty(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException(INPUT_NAME_IS_EMPTY);
        }
    }

    private static void validateIsValidName(String trimmedName) {
        if (trimmedName.isBlank() || trimmedName.length() > 5) {
            throw new IllegalArgumentException(INVALID_CAR_NAME + trimmedName);
        }
    }

    private static void validateTriesIsNullOrEmpty(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException(INPUT_TRIES_IS_EMPTY);
        }
    }

    private static void validateTriesIsValid(int v) {
        if (v < VALID_TRY) {
            throw new IllegalArgumentException(String.format(TRY_COUNT_FORMAT, VALID_TRY));
        }
    }
}
