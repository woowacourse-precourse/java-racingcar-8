package racingcar.model;

import racingcar.common.exception.ErrorMessage;

public final class CarName {
    private static final int MAX_LENGTH = 5;
    private final String value;

    public CarName(final String raw) {
        final String name = normalize(raw);
        validateName(name);
        this.value = name;
    }

    public String value() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }

    private String normalize(final String raw) {
        if (raw == null) {
            return null;
        }
        return raw.trim();
    }

    private void validateName(final String name) {
        if (isTooShort(name)) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_NULL_OR_BLANK.getMessage());
        }

        if (isTooLong(name)) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_TOO_LONG.getMessage());
        }

        if (hasNonPrintableCharacter(name)) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_NON_PRINTABLE.getMessage());
        }
    }

    private boolean hasNonPrintableCharacter(final String str) {
        return str.codePoints().anyMatch(Character::isISOControl);
    }

    private boolean isTooLong(final String str) {
        return str.length() > MAX_LENGTH;
    }

    private boolean isTooShort(final String str) {
        return str == null || str.isBlank();
    }
}
