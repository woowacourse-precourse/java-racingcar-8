package racingcar.domain.car;

public class Position {
    private final int value;

    private Position(int position) {
        this.value = position;
    }

    public static Position init() {
        return new Position(0);
    }

    public Position move(int movement) {
        return new Position(value + movement);
    }

    public int getValue() {
        return value;
    }
}
