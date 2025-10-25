package racingcar.model;

public final class Position {
    private int value;

    private Position(final int value) {
        this.value = value;
    }

    public static Position zero() {
        return new Position(0);
    }

    public void increase() {
        value++;
    }

    public int value() {
        return value;
    }
}
