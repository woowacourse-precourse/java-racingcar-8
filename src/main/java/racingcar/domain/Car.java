package racingcar.domain;

public class Car {

    private final String name;
    private int position;
    private final MovementStrategy strategy;

    public Car(String name) {
        this(name, new RandomMovementStrategy());
    }

    public Car(String name, MovementStrategy strategy) {
        this.name = name;
        this.position = 0;
        this.strategy = strategy;
    }

    public void move() {
        if (strategy.isMovable()) {
            this.position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}