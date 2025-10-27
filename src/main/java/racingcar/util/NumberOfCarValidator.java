package racingcar.util;

import racingcar.error.ErrorMessages;

public class NumberOfCarValidator {
    private static final int MIN = 2;

    public static void validate(int carCount) {
        if (carCount < MIN)
            throw new IllegalArgumentException(ErrorMessages.CAR_COUNT_UNDER_MINIMUM);
    }
}
