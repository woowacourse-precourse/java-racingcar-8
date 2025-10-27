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

    public void move(final MovingRule movingRule) {
        if (movingRule.movable()) {
            this.position = this.position.increase();
        }
    }

    public boolean isPositionAt(final Position otherPosition) {
        return this.position.equals(otherPosition);
    }

    public Name getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }
}
