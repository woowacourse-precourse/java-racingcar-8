package racingcar.domain.car;

import static racingcar.message.ErrorMessage.CAR_NAME_IS_NOT_BLANK;
import static racingcar.message.ErrorMessage.CAR_NAME_MAX_LENGTH_IS_5;

public class CarName {

    private static final Integer CAR_NAME_MAX_LENGTH = 5;

    private final String value;

    private CarName(String value) {
        validateNameIsNotBlank(value);
        validateNameLength(value);
        this.value = value;
    }

    public static CarName from(String name) {
        return new CarName(name.trim());
    }

    private void validateNameIsNotBlank(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(CAR_NAME_IS_NOT_BLANK.getMessage());
        }
    }

    private void validateNameLength(String name) {
        if (name.length() > CAR_NAME_MAX_LENGTH) {
            throw new IllegalArgumentException(CAR_NAME_MAX_LENGTH_IS_5.getMessage());
        }
    }

    @Override
    public String toString() {
        return value;
    }

}
