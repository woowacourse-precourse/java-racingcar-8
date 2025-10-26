package racingcar.model;

import racingcar.global.exception.UserInputException;

import java.util.Objects;

import static racingcar.global.exception.ErrorCode.BLANK_CAR_NAME;
import static racingcar.global.exception.ErrorCode.CAR_NAME_TOO_LONG;

public class Car implements Comparable<Car> {

    public static final int CAR_NAME_MAX_LENGTH = 5;

    private final String name;
    private int mileage;

    public Car(String name) {
        this(name, 0);
    }

    public Car(String name, int mileage) {
        validateCarName(name);
        this.name = name;
        this.mileage = mileage;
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

    public boolean hasSameMileage(Car other) {
        return this.mileage == other.mileage;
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


    @Override
    public int compareTo(Car o) {
        return this.mileage - o.mileage;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(mileage);
    }

    public String getName() {
        return name;
    }

    public int getMileage() {
        return mileage;
    }
}
