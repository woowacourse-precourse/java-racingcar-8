package racingcar.model;

import racingcar.exception.ErrorMessage;

public class Car {

    private final static int MAX_LENGTH = 5;

    private String name; // 자동차 이름
    private int position; // 자동차의 현재 위치

    public Car(String name) {
        validateNameLength(name);
        this.name = name;
        this.position = 0;
    }

    private void validateNameLength(String name) {
        if (name.length() > MAX_LENGTH || name.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NAME_LENGTH.getMessage());
        }
    }

    public void increasePosition() {
        this.position += 1;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
