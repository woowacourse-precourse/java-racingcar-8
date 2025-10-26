package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;
import racingcar.exception.ErrorCode;

public class Car implements Comparable<Car> {

    private static final String CAR_NAME_CONVENTION = "\\w{1,5}";
    private static final String COLON = " : ";
    private static final String DISTANCE_MARK = "-";

    private final MoveStrategy moveStrategy;
    private final String name;
    private int distance;

    public Car(MoveStrategy moveStrategy, String name) {
        validateNameConvention(name);
        this.moveStrategy = moveStrategy;
        this.name = name;
        this.distance = 0;
    }

    private void validateNameConvention(String name) {
        if (!name.matches(CAR_NAME_CONVENTION)) {
            throw new IllegalArgumentException(ErrorCode.INVALID_CAR_NAME.message());
        }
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
    public int compareTo(Car other) {
        return Integer.compare(this.distance, other.distance);
    }

    @Override
    public String toString() {
        return name + COLON + DISTANCE_MARK.repeat(distance);
    }
}
