package domain;

import static constants.ErrorMessages.COUNT_ERROR_MESSAGE;
import static constants.ErrorMessages.NAME_FORMAT_ERROR_MESSAGE;
import static constants.ErrorMessages.NAME_LENGTH_ERROR_MESSAGE;

import java.util.List;

public class InputValidator {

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
