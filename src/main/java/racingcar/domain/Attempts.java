package racingcar.domain;

import racingcar.exception.ErrorMessage;

public class Attempts {
    private static final int MIN_ATTEMPTS = 0;
    private final int count;

    public Attempts(String rawInput) {
        int rawCount = parseCount(rawInput);
        validateCount(rawCount);
        this.count = rawCount;
    }

    public int getCount() {
        return count;
    }

    private int parseCount(String rawInput) {
        try {
            return Integer.parseInt(rawInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ATTEMPTS_NOT_NUMBER);
        }
    }

    private void validateCount(int count) {
        if (count < MIN_ATTEMPTS) {
            throw new IllegalArgumentException(ErrorMessage.ATTEMPTS_LESS_THAN_ZERO);
        }
    }
}
