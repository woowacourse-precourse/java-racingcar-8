package racingcar.model;

import racingcar.model.exception.RoundsBlankException;
import racingcar.model.exception.RoundsOutOfBoundException;
import racingcar.util.StringToIntegerParser;

public final class Rounds {
    public static final int MIN_ROUNDS = 1;
    public static final int MAX_ROUNDS = 100;
    public static final String ROUNDS_RANGE_ERROR_MESSAGE = String.format("시도할 횟수는 %d이상 %d이하입니다", MIN_ROUNDS, MAX_ROUNDS);
    public static final String ROUNDS_BLANK_ERROR_MESSAGE = "시도할 횟수를 입력하지 않았습니다";

    private int value;

    private Rounds(final int value) {
        validateBound(value);
        this.value = value;
    }

    public static Rounds of(final String value) {
        validateBlank(value);
        return new Rounds(StringToIntegerParser.parseInt(value));
    }

    private static void validateBlank(final String value) {
        if (value.isBlank())
            throw new RoundsBlankException(ROUNDS_BLANK_ERROR_MESSAGE);
    }

    private void validateBound(final int value) {
        if (value < MIN_ROUNDS || value > MAX_ROUNDS)
            throw new RoundsOutOfBoundException(ROUNDS_RANGE_ERROR_MESSAGE);
    }

    public void advance() {
        value--;
    }

    public boolean isNotFinished() {
        return value != 0;
    }
}
