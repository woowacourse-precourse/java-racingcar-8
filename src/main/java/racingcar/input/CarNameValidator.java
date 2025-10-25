package racingcar.input;

public class CarNameValidator {

    public void validate(String[] carNames) {

        for (String carName : carNames) {

            validateLength(carName);
            validatePattern(carName);
        }
    }

    private void validateLength(String carName) {

        if (carName.length() > 5) {
            throw new IllegalArgumentException();
        }
    }

    private void validatePattern(String carName) {

        if (!carName.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException();
        }
    }
}
