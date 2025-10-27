package racingcar.util;

import racingcar.error.ErrorMessages;

public class CarNameValidator {
    public static void validate(String carName) {
        validateNotBlank(carName);
    }

    private static void validateNotBlank(String carName) {
        if (carName == null || carName.isEmpty())
            throw new IllegalArgumentException(ErrorMessages.BLANK_CAR_NAME);
    }
}
