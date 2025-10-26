package racingcar.model.vo;

import java.util.Objects;

public final class Position {
    private final int value;

    private Position(final int value) {
        this.value = value;
    }

    public static Position zero() {
        return new Position(0);
    }

    public Position increase() {
        return new Position(value + 1);
    }

    public int value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return value == position.value;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
