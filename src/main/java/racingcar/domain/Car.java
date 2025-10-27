package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;
import racingcar.exception.ErrorCode;

public class Car implements Comparable<Car> {

    private static final String CAR_NAME_CONVENTION = "^[가-힣a-zA-Z0-9]{1,5}";
    private static final String NAME_DISTANCE_SEPARATOR = " : ";
    private static final String DISTANCE_MARK = "-";
    private static final int INITIAL_DISTANCE = 0;

    private final MoveStrategy moveStrategy;
    private final String name;
    private int distance;

    public Car(MoveStrategy moveStrategy, String name) {
        validateNameConvention(name);
        this.moveStrategy = moveStrategy;
        this.name = name;
        this.distance = INITIAL_DISTANCE;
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

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Car other) {
        return Integer.compare(this.distance, other.distance);
    }

    @Override
    public String toString() {
        return name + NAME_DISTANCE_SEPARATOR + DISTANCE_MARK.repeat(distance);
    }
}
