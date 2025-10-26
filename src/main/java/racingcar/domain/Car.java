package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;
import racingcar.util.StringUtil;

public class Car {

    public static final int MAX_NAME_LENGTH = 5;

    private static final String NAME_DISTANCE_SEPARATOR = " : ";
    private static final String DISTANCE_SYMBOL = "-";

    private final String name;
    private final MoveStrategy moveStrategy;

    private int distance = 0;

    public Car(String name, MoveStrategy moveStrategy) {
        validateName(name);
        this.name = name;
        this.moveStrategy = moveStrategy;
    }

    private void validateName(String name) {
        if (!StringUtil.hasText(name)) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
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

    @Override
    public String toString() {
        return name + NAME_DISTANCE_SEPARATOR + DISTANCE_SYMBOL.repeat(distance);
    }
}
