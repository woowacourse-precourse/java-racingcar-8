package racingcar.model;

import racingcar.model.strategy.MoveStrategy;
import racingcar.util.ErrorCode;

public class Car {
    private static final int START_LOCATION = 0;
    private static final int MAX_NAME_LENGTH = 5;

    private final String name;
    private int location;

    private Car(String name, int location) {
        validateName(name);
        this.name = name;
        this.location = location;
    }

    public static Car fromName(String name) {
        return new Car(name, START_LOCATION);
    }

    public void moveForward(MoveStrategy moveStrategy) {
        if (moveStrategy.isMovable()) {
            location++;
        }
    }

    public CarInfo getCarInfo() {
        return CarInfo.of(name, location);
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(ErrorCode.NAME_IS_BLANK.getMessage());
        }

        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    ErrorCode.NAME_EXCEEDS_MAX_LENGTH.getMessage().formatted(MAX_NAME_LENGTH));
        }
    }
}
