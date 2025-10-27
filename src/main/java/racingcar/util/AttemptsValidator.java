package racingcar.util;

import racingcar.error.ErrorMessages;

public class AttemptsValidator {
    public static final int MIN_ATTEMPTS = 1;

    public static void validate(String attempts) {
        int attemptsInt = convertToInt(attempts);
        if (attemptsInt < MIN_ATTEMPTS)
            throw new IllegalArgumentException(ErrorMessages.ATTEMPTS_UNDER_MINIMUM);
    }

    private static int convertToInt(String attempts) {
        try {
            return Integer.parseInt(attempts);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.ATTEMPTS_IS_NOT_INTEGER);
        }
    }
}
