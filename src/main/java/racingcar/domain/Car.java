package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;

public class Car {

    private final MoveStrategy moveStrategy;
    private final String name;
    private int distance;

    public Car(MoveStrategy moveStrategy, String name) {
        this.moveStrategy = moveStrategy;
        this.name = name;
        this.distance = 0;
    }

    public void tryToMove() {
        if (moveStrategy.canMove()) {
            distance++;
        }
    }

    public int getDistance() {
        return distance;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(distance);
    }
}
