package racingcar.domain.input;

import racingcar.constant.ErrorMessage;

public class TryCount {
    private static final int MIN_COUNT = 1;
    
    private final int value;
    
    public TryCount(String input) {
        int count = parseToInt(input);
        validate(count);
        this.value = count;
    }
    
    private int parseToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_TRY_COUNT_FORMAT);
        }
    }
    
    private void validate(int count) {
        if (count < MIN_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_TRY_COUNT);
        }
    }
    
    public int getValue() {
        return value;
    }
}