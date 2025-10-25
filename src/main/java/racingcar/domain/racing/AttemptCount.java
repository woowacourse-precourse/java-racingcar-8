package racingcar.domain.racing;

import racingcar.exception.ErrorMessage;

public class AttemptCount {
    private static final int MIN_VALUE = 0;
    
    private final int value;

    private AttemptCount(int value) {
        this.value = value;
    }

    public static AttemptCount create(String input) {
        int value = validate(input);
        return new AttemptCount(value);
    }

    private static int validate(String input) {
        try {
            int value = Integer.parseInt(input);
            if (value < MIN_VALUE) throw new IllegalArgumentException(ErrorMessage.INVALID_ATTEMPT_COUNT_RANGE.toString());
            
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ATTEMPT_COUNT_FORMAT.toString());
        }
    }

    public int getValue() {
        return value;
    }
}
