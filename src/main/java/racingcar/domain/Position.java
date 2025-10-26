package racingcar.domain;

public class Position {
    private final int value;

    public Position(int value) {
        this.value = value;
    }

    public Position move() {
        return new Position(value + 1);
    }

    public int value() {
        return value;
    }
}
