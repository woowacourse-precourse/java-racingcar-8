package racingcar.util;

import racingcar.error.ErrorMessages;

public class AttemptsValidator {
    public static final int MIN_ATTEMPTS = 1;

    public static void validate(int attempts) {
        if (attempts < MIN_ATTEMPTS)
            throw new IllegalArgumentException(ErrorMessages.ATTEMPTS_UNDER_MINIMUM);
    }
}
