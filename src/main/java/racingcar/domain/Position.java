package racingcar.domain;

import racingcar.exception.ErrorMessage;

public class Position implements Comparable<Position> {
    private final int value;

    public Position() {
        this.value = 0;
    }

    public Position(int value) {
        validate(value);
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public Position moveForward() {
        return new Position(this.value + 1);
    }

    @Override
    public int compareTo(Position other) {
        return Integer.compare(this.value, other.value);
    }

    private void validate(int value) {
        if (value < 0) {
            throw new IllegalArgumentException(ErrorMessage.POSITION_LESS_THAN_ZERO);
        }
    }
}
