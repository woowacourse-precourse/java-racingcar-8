package racingcar.domain.car;

public class Position {

    public static final int START_POSITION = 0;
    public static final int FORWARD = 1;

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

}
