package racingcar;

public class Car {
    private final Name name;
    private Position position;

    public Car(final Name name, final Position position) {
        this.name = name;
        this.position = position;
    }

    public Name getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }
}
