package racingcar.util;

import racingcar.common.exception.ErrorMessage;

public class NumberParser {
    private NumberParser() {
    }

    public static int parsePositiveInt(final String raw) {
        if (isEmptyInput(raw)) {
            throw new IllegalArgumentException(ErrorMessage.ROUND_INPUT_NULL_OR_BLANK.getMessage());
        }

        final String trimmed = raw.trim();

        if (hasOnlyDigits(trimmed)) {
            throw new IllegalArgumentException(ErrorMessage.ROUND_CONTAINS_SYMBOL.getMessage());
        }

        final int value;
        try {
            value = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ROUND_NOT_A_NUMBER.getMessage());
        }

        if (!isPositiveInt(value)) {
            throw new IllegalArgumentException(ErrorMessage.ROUNDS_MUST_BE_POSITIVE.getMessage());
        }

        return value;
    }

    private static boolean isEmptyInput(final String str) {
        return str == null || str.isBlank();
    }

    private static boolean hasOnlyDigits(final String str) {
        return !str.chars().allMatch(Character::isDigit);
    }

    private static boolean isPositiveInt(final int value) {
        return value > 0;
    }
}
