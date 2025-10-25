package racingcar.domain.car;

import java.util.Objects;

public class Position {

    public static final int START_POSITION = 0;
    public static final int FORWARD = 1;
    public static final String DISPLAY_POSITION = "-";

    private final int value;

    private Position() {
        this(START_POSITION);
    }

    private Position(int value) {
        this.value = value;
    }

    public static Position from(int value) {
        return new Position(value);
    }

    public static Position from() {
        return new Position();
    }

    public Position move() {
        return new Position(value + FORWARD);
    }

    public int compareTo(Position position) {
        return Integer.compare(this.value, position.value);
    }

    @Override
    public String toString() {
        return DISPLAY_POSITION.repeat(value);
    }

    @Override
    public boolean equals(Object other) {
        if(this == other) return true;
        if(other == null || getClass() != other.getClass()) return false;
        return value == ((Position) other).value;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

}
