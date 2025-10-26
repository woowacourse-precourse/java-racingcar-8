package model;

import java.util.List;

public class InputValidator {

    private static final String NAME_LENGTH_ERROR_MESSAGE = "Car name must not exceed 5 characters";
    private static final String NAME_FORMAT_ERROR_MESSAGE = "Car name must contain only letters and numbers";
    private static final String COUNT_ERROR_MESSAGE = "Try count cannot be negative";

    public void validateCarName(List<String> carNames) {
        for (String carName : carNames) {
            checkCarNameValidity(carName);
        }
    }

    public void validateTryCount(int tryCount) {
        if (tryCount <= 0) {
            throw new IllegalArgumentException(COUNT_ERROR_MESSAGE);
        }
    }

    private static void checkCarNameValidity(String carName) {
        if (carName.length() > 5) {
            throw new IllegalArgumentException(NAME_LENGTH_ERROR_MESSAGE);
        }
        if (!carName.matches("^[a-zA-Z0-9 ]+$")) {
            throw new IllegalArgumentException(NAME_FORMAT_ERROR_MESSAGE);
        }
    }

}
