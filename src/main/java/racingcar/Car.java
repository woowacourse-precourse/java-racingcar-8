package racingcar;

import racingcar.strategy.MovementStrategy;

public class Car {
    private static final int INITIAL_POSITION = 0;

    private final String name;
    private final MovementStrategy movementStrategy;
    private int position;

    public Car(String name, MovementStrategy movementStrategy) {
        this.name = name;
        this.movementStrategy = movementStrategy;
        this.position = INITIAL_POSITION;
    }

    public void move() {
        if (movementStrategy.shouldMove()) {
            position++;
        }
    }

    public boolean isAtPosition(int position) {
        return this.position == position;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}