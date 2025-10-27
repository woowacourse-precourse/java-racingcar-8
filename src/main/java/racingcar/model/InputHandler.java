package racingcar.model;

import racingcar.util.ErrorCode;

public class InputHandler {
    private static final int MINIMUM_ATTEMPTS_COUNT = 1;

    public String[] parseCarNames(String input) {
        return input.split(",");
    }

    public void validateAttemptsCount(int attempts) {
        if (attempts < MINIMUM_ATTEMPTS_COUNT) {
            throw new IllegalArgumentException(
                    ErrorCode.INVALID_ATTEMPTS_COUNT.getMessage().formatted(MINIMUM_ATTEMPTS_COUNT));
        }
    }
}
