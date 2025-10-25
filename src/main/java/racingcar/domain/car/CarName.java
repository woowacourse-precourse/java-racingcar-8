package racingcar.domain.car;

import racingcar.exception.ErrorMessage;

public class CarName {
    private final String name;

    public CarName(String name) {
        validate(name);
        this.name = name;
    }

    private void validate(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NAME_EMPTY.toString());
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NAME_LENGTH.toString());
        }
        if (name.contains(",")) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NAME_CONTAINS_COMMA.toString());
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
