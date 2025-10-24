package racingcar.presentation.controller.validation;

public class InputValidator {

    private static final int MAXIMUM_CAR_NAME_LENGTH = 5;

    private InputValidator() {
    }

    public static void carNameValidate(String carName) {
        if (carName.length() >= MAXIMUM_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5글자를 넘길 수 없습니다.");
        }
    }
}
