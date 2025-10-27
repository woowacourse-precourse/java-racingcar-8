package racingcar.util;

import racingcar.error.ErrorMessages;

import java.util.IllformedLocaleException;

public class NumberOfCarValidator {
    private static final int MIN = 2;

    public static void validate(int carCount) {
        if (carCount < MIN)
            throw new IllformedLocaleException(ErrorMessages.CAR_COUNT_UNDER_MINIMUM);
    }
}
