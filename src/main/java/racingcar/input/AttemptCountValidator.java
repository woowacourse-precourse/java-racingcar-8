package racingcar.input;

import racingcar.exception.ErrorMessage;

public class AttemptCountValidator {
    private static final int MIN_COUNT = 1;

    public static void validate(int count) {
        if (count < MIN_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ATTEMPT_COUNT.getMessage());
        }
    }
}
