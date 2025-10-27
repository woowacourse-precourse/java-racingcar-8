package racingcar.validation;

import static racingcar.validation.Exceptions.CAR_NAME_TOO_LONG;

public class CarValidator implements Validator<String> {
    private static final int MAX_CAR_NAME_LENGTH = 5;

    @Override
    public void validate(String carName) {
        validateLength(carName);
    }

    public void validateLength(String carName) {
        if (carName.length() > MAX_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException(CAR_NAME_TOO_LONG.getMessage());
        }
    }
}
