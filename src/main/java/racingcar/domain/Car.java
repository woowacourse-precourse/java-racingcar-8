package racingcar.domain;

import static racingcar.exception.ExceptionMessage.INVALID_CAR_NAME;

public class Car {

    public static final int MAX_NAME_LENGTH = 5;
    public static final int DEFAULT_POSITION = 0;
    
    private final String name;
    private int position;

    public Car(String name) {
        validateIsValidName(name);
        this.name = name;
        this.position = 0;
    }

    private void validateIsValidName(String name) {
        if (name.isEmpty() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(INVALID_CAR_NAME);
        }
    }

    public void move(boolean canMove) {
        if (canMove) {
            position++;
        }
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    public void resetPosition() {
        this.position = DEFAULT_POSITION;
    }

}
