package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;
import racingcar.exception.ErrorCode;

public class Car {

    private static final int MAXIMUM_NAME_LENGTH = 5;

    private final MoveStrategy moveStrategy;
    private final String name;
    private int distance;

    public Car(MoveStrategy moveStrategy, String name) {
        validateName(name);
        this.moveStrategy = moveStrategy;
        this.name = name;
        this.distance = 0;
    }

    private void validateName(String name) {
        validateNameIsNullOrBlank(name);
        validateLengthOfName(name);
    }

    private void validateNameIsNullOrBlank(String name) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException(ErrorCode.INVALID_CAR_NAME.message());
        }
    }

    private void validateLengthOfName(String name) {
        if(name.length() > MAXIMUM_NAME_LENGTH) {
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
    public String toString() {
        return name + " : " + "-".repeat(distance);
    }
}
