package racingcar.model.vo;

public final class Position {
    private final int value;

    private Position(final int value) {
        this.value = value;
    }

    public static Position of(final int value) {
        return new Position(value);
    }

    public static Position zero() {
        return Position.of(0);
    }
}
