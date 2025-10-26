package racingcar.model;

import java.util.Objects;

public record CarName(String value) {
    private static final int NAME_MAX_LEN = 5;

    public CarName {
        validateLetterOrDigit(value);
    }

    private static void validateCarName(String value) {
        validateEmpty(value);
        validateLength(value);
        validateLetterOrDigit(value);
    }

    private static void validateEmpty(String value) {
        if (Objects.isNull(value) || value.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    private static void validateLength(String value) {
        if (value.length() > NAME_MAX_LEN) {
            throw new IllegalArgumentException();
        }
    }

    private static void validateLetterOrDigit(String value) {
        if (!value.chars().allMatch(Character::isLetterOrDigit))
            throw new IllegalArgumentException();
    }

}
