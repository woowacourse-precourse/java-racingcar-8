package racingcar.model;

import racingcar.exception.ApplicationException;
import racingcar.exception.CarException;

import java.util.Objects;

public class Car {

    private static final String CAR_NAME_PATTERN = "^[a-zA-Z가-힣]+$";
    private static final int MAXIMUM_CAR_NAME_LENGTH = 5;
    private static final int MOVING_THRESHOLD = 4;

    private final String name;
    private int position;

    private Car(String name) {
        validateCarName(name);
        this.name = name;
        this.position = 0;
    }

    public static Car from(String name) {
        validateCarName(name);
        return new Car(name);
    }

    private static void validateCarName(String name) {
        validateNameIsNotBlank(name);
        validateNameLength(name);
        validateNamePattern(name);
    }

    private static void validateNameIsNotBlank(String name) {
        if (Objects.isNull(name) || name.isEmpty()) {
            throw new ApplicationException(CarException.NAME_CANNOT_BE_BLANK);
        }
    }

    private static void validateNameLength(String name) {
        if (name.length() > MAXIMUM_CAR_NAME_LENGTH) {
            throw new ApplicationException(CarException.NAME_CANNOT_EXCEED_MAX_LENGTH, MAXIMUM_CAR_NAME_LENGTH);
        }
    }

    private static void validateNamePattern(String name) {
        if (!name.matches(CAR_NAME_PATTERN)) {
            throw new ApplicationException(CarException.NAME_CONTAINS_INVALID_CHARACTERS);
        }
    }

    public void tryMove(int randomNumber) {
        if (randomNumber >= MOVING_THRESHOLD) {
            this.position++;
        }
    }

    public boolean isSamePosition(int position) {
        return this.position == position;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
