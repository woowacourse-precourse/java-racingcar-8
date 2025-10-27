package racingcar.util;

import racingcar.error.ErrorMessages;

public class CarNameValidator {
    public static final int MAX_LENGTH = 5;

    public static void validate(String carName) {
        validateNotBlank(carName);
        validateNameLength(carName);
    }

    private static void validateNotBlank(String carName) {
        if (carName == null || carName.isEmpty())
            throw new IllegalArgumentException(ErrorMessages.BLANK_CAR_NAME);
    }

    private static void validateNameLength(String carName) {
        if (carName.length() > MAX_LENGTH)
            throw new IllegalArgumentException(ErrorMessages.CAR_NAME_LENGTH_EXCEEDED);
    }
}
