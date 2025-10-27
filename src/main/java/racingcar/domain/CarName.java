package racingcar.domain;

import racingcar.exception.ErrorMessage;

public class CarName {
    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;
    private final String name;

    public CarName(String rawName) {
        validateNull(rawName);
        String name = rawName.trim();
        validateLength(name);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private void validateNull(String name) {
        if (name == null) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_NOT_NULL);
        }
    }

    private void validateLength(String name) {
        if (isLessThanMinLength(name)) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NANE_LENGTH_INVALID);
        }
        if (isGreaterThanMaxLength(name)) {
            throw new IllegalArgumentException(ErrorMessage.CAR_NANE_LENGTH_INVALID);
        }
    }

    private boolean isLessThanMinLength(String name) {
        return name.length() < MIN_NAME_LENGTH;
    }

    private boolean isGreaterThanMaxLength(String name) {
        return name.length() > MAX_NAME_LENGTH;
    }
}
