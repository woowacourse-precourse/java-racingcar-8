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

    @Override
    public String toString() {
        return name + " : " + "-".repeat(distance);
    }
}
