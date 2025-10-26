package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_EMPTY;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_TOO_LONG;

import java.util.Objects;
import racingcar.util.StringUtils;

public class CarName {

    private static final int MAX_NAME_LENGTH = 5;

    private final String value;

    public static CarName of(String name) {
        String trimmedName = name.strip();
        validateName(trimmedName);
        return new CarName(trimmedName);
    }

    private CarName(String value) {
        this.value = value;
    }

    private static void validateName(String trimmedName) {
        validateNotBlank(trimmedName);
        validateLength(trimmedName);
    }

    private static void validateNotBlank(String name) {
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_EMPTY.getMessage());
        }
    }

    private static void validateLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_TOO_LONG.getMessage());
        }
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CarName carName = (CarName) o;
        return Objects.equals(value, carName.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
