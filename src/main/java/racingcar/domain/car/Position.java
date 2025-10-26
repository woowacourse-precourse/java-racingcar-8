package racingcar.domain.car;

import racingcar.constant.ErrorMessage;

public class Position {
    private static final int INITIAL_POSITION = 0;
    
    private final int value;
    
    public Position(int value) {
        validate(value);
        this.value = value;
    }
    
    public static Position initial() {
        return new Position(INITIAL_POSITION);
    }
    
    private void validate(int value) {
        if (value < 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_POSITION);
        }
    }
    
    public Position increase() {
        return new Position(this.value + 1);
    }
    
    public int getValue() {
        return value;
    }
    
    public boolean isGreaterThan(Position other) {
        return this.value > other.value;
    }
    
    public boolean isSameAs(Position other) {
        return this.value == other.value;
    }
}