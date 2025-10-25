package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;

public class Car {

    private final String name;
    private final MoveStrategy moveStrategy;

    private int distance = 0;

    public Car(String name, MoveStrategy moveStrategy) {
        this.name = name;
        this.moveStrategy = moveStrategy;
    }

    public void move() {
        if (moveStrategy.canMove()) {
            distance++;
        }
    }

    public Car fartherCar(Car other) {
        if (this.distance > other.distance) {
            return this;
        }
        return other;
    }

    public boolean isSamePositionAs(Car other) {
        return this.distance == other.distance;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(distance);
    }
}
