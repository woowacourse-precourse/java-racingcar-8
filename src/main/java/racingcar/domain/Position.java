package racingcar.domain;

public final class Position {
    private final int value;

    private Position(int value) {
        this.value = value;
    }

    public static Position zero() {
        return new Position(0);
    }

    public Position advance() {
        return new Position(value + 1);
    }

    public int value() {
        return value;
    }
}
