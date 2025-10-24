package racingcar.domain;

import racingcar.exception.UserInputException;

import java.util.Objects;

import static racingcar.exception.ErrorCode.BLANK_CAR_NAME;
import static racingcar.exception.ErrorCode.CAR_NAME_TOO_LONG;

public class Car {

    public static final int CAR_NAME_MAX_LENGTH = 5;

    private final String name;
    private int mileage;

    public Car(String name) {
        validateCarName(name);
        this.name = name;
        mileage = 0;
    }

    private void validateCarName(String carName) {
        validateBlankName(carName);
        validateNameLength(carName);
    }

    private void validateBlankName(String carName) {
        if (carName.isBlank()) {
            throw new UserInputException(BLANK_CAR_NAME);
        }
    }

    private void validateNameLength(String carName) {
        if (carName.length() > CAR_NAME_MAX_LENGTH) {
            throw new UserInputException(CAR_NAME_TOO_LONG, carName);
        }
    }

    public int moveForward() {
        return ++mileage;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Car car)) return false;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
