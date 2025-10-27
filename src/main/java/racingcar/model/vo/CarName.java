package racingcar.model.vo;

import racingcar.model.exception.CarNameLengthExceededException;
import racingcar.model.exception.CarNameNotAlphabeticException;

import java.util.Objects;

public final class CarName {
    public static final int MAX_LENGTH_CAR_NAME = 5;
    public static final String INVALID_NAME_ERROR_MESSAGE = "자동차의 이름은 영어만 가능합니다.";
    public static final String INVALID_LENGTH_NAME_ERROR_MESSAGE = "자동차의 이름은 %d자 이하만 가능합니다.";

    private final String value;

    private CarName(final String value) {
        validate(value);
        this.value = value;
    }

    public static CarName of(final String value) {
        return new CarName(value);
    }

    public String value() {
        return value;
    }

    private void validate(final String value) {
        validateLength(value);
        validateLanguage(value);
    }

    private void validateLength(final String value) {
        if (value.length() > MAX_LENGTH_CAR_NAME)
            throw new CarNameLengthExceededException(String.format(INVALID_LENGTH_NAME_ERROR_MESSAGE, MAX_LENGTH_CAR_NAME));
    }

    private void validateLanguage(final String value) {
        if (!value.matches("^[a-zA-Z]+$"))
            throw new CarNameNotAlphabeticException(INVALID_NAME_ERROR_MESSAGE);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CarName carName = (CarName) o;
        return Objects.equals(value, carName.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
