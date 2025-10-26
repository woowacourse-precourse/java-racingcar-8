package racingcar.entity;

import java.util.Objects;

public class Position {
    public static Position ZERO = new Position(0);
    private final Integer value;

    public Position(Integer value) {
        this.value = value;
    }

    public Position moveForward() {
        return new Position(value + 1);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Position position = (Position) o;
        return Objects.equals(value, position.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
