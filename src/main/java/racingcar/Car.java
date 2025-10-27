package racingcar;

public class Car {
    private static final int START_POSITION = 0;

    private final Name name;
    private Position position;

    private Car(final Name name, final Position position) {
        this.name = name;
        this.position = position;
    }

    public static Car of(final Name name) {
        Position position = new Position(START_POSITION);
        return new Car(name, position);
    }

    public Name getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }

    public void move(MovingRule movingRule) {
        if (movingRule.moveable()) {
            this.position = this.position.increase();
        }
    }
}
