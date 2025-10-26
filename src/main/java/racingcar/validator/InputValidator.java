package racingcar.validator;


import racingcar.constant.Constants;
import racingcar.error.Error;

public class InputValidator {
    private final String value;

    private InputValidator(String value) {
        this.value = value;
    }

    public static InputValidator of(String value) {
        return new InputValidator(value);
    }

    public InputValidator checkEmpty() {
        if (value.isEmpty()) {
            throw new IllegalArgumentException(Error.EMPTY.getMessage());
        }
        return new InputValidator(value);
    }

    public InputValidator checkNumeric() {
        if (!value.matches(Constants.NUMERIC_REGEX)) {
            throw new IllegalArgumentException(Error.NONE_NUMERIC.getMessage());
        }
        return this;
    }

    public String getValue() {
        return value;
    }

    public int asInt() {
        return Integer.parseInt(value);
    }
}
