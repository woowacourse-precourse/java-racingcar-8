package racingcar.domain;

import racingcar.constants.Messages;

public class Car {
    private static final int MIN_ROLL_TO_MOVE = 4;
    private static final int MOVE_VALUE = 1;
    private static final int MAX_NAME_LENGTH = 5;
    private final String name;
    private int location;

    public Car(String name) {
        validate(name);
        this.name = name;
        this.location = 0;
    }

    private void validate(String name) {
        validateBlank(name);
        validateNameLength(name);
    }


    private void validateBlank(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(Messages.CAR_NAME_BLANK_ERROR.get());
        }
    }

    private void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(Messages.CAR_NAME_LENGTH_ERROR.get());
        }
    }

    public String getName() {
        return name;
    }

    public int getLocation() {
        return location;
    }

    public void moveByRoll(int rollResult) {
        if (MIN_ROLL_TO_MOVE <= rollResult) {
            this.location += MOVE_VALUE;
        }
    }
}
