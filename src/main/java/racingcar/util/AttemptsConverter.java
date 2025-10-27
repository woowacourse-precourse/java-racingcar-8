package racingcar.util;

import racingcar.error.ErrorMessages;

public class AttemptsConverter {
    public static int toInt(String attempts) {
        try {
            return Integer.parseInt(attempts);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.ATTEMPTS_IS_NOT_INTEGER);
        }
    }
}
