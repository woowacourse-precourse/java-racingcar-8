package racingcar.domain;

public class Car {
    private final Name name;
    private Position position;

    public Car(String name) {
        this.name = new Name(name);
        this.position = new Position(0);
    }

    public void move(MoveStrategy strategy) {
        if (strategy.isMovable()) {
            position = position.move();
        }
    }

    public String getName() {
        return name.value();
    }

    public int getPosition() {
        return position.value();
    }

    @Override
    public String toString() {
        return name.value() + " : " + "-".repeat(position.value());
    }
}
