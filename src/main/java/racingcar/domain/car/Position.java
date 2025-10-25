package racingcar.domain.car;

public class Position {

    private final int value;

    private Position() {
        this(0);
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

}
