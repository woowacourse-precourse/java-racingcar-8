package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;

public class Car {

    public static final int MAX_NAME_LENGTH = 5;

    private final String name;
    private final MoveStrategy moveStrategy;

    private int distance = 0;

    public Car(String name, MoveStrategy moveStrategy) {
        validateNameLength(name);
        this.name = name;
        this.moveStrategy = moveStrategy;
    }

    private void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 " + MAX_NAME_LENGTH + "자 이하여야 합니다.");
        }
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

    public int getDistance() {
        return distance;
    }
}
