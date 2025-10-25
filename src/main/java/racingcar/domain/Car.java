package racingcar.domain;

import racingcar.exception.ErrorMessage;

public class Car {

    private final static int INITIAL_VALUE = 0;
    private final static int MAX_CAR_NAME_LENGTH = 5;

    private final String name;
    private int position;

    public Car(String name) {
        validate(name);
        this.name = name;
        this.position = INITIAL_VALUE;
    }

    public void move() {
        this.position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    private void validate(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.NOT_EMPTY_CAR_NAME.getMessage());
        }

        if (name.length() > MAX_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NAME_RANGE.getMessage(name));
        }
    }
}
