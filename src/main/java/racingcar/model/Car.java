package racingcar.model;

import racingcar.exception.ErrorMessage;

public class Car {

    private static final String NAME_FORMAT_REGEX = "^[a-zA-Z0-9]+$";
    private static final int MAX_LENGTH = 5;
    private static final String POSITION_FORMAT = "%s : %s";

    private String name; // 자동차 이름
    private int position; // 자동차의 현재 위치

    public Car(String name) {
        validateNameLength(name);
        validateNameFormat(name);
        this.name = name;
        this.position = 0;
    }

    private void validateNameLength(String name) {
        if (name.length() > MAX_LENGTH || name.isEmpty()) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_CAR_NAME_LENGTH.getMessage()
            );
        }
    }

    private void validateNameFormat(String name) {
        if (!name.matches(NAME_FORMAT_REGEX)) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_CAR_NAME_FORMAT.getMessage());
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

    public String formatStatus() {
        return String.format(POSITION_FORMAT, name, "-".repeat(position));
    }
}
