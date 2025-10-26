package racingcar.validator;

import java.util.List;

public class CarValidator {

    public static final int MIN_NUMBER_OF_CARS = 2;
    public static final int MAX_CAR_NAME_LENGTH = 5;
    public static final String INVALID_NUMBER_OF_CARS_ERROR_MESSAGE = String.format("%d대 이상의 자동차를 입력해주세요.",
            MIN_NUMBER_OF_CARS);
    public static final String INVALID_CAR_NAME_LENGTH_ERROR_MESSAGE = String.format("자동차 이름은 %d자 이하만 가능합니다.",
            MAX_CAR_NAME_LENGTH);
    public static final String CAR_NAME_IS_EMPTY_ERROR_MESSAGE = "올바르지 않은 입력입니다.";

    public static void validateNumber(List<String> carNames) {
        if (carNames.size() < MIN_NUMBER_OF_CARS) {
            throw new IllegalArgumentException(INVALID_NUMBER_OF_CARS_ERROR_MESSAGE);
        }
    }

    public static void validateName(String carName) {
        if (carName.isEmpty()) {
            throw new IllegalArgumentException(CAR_NAME_IS_EMPTY_ERROR_MESSAGE);
        }
        if (carName.length() > MAX_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_LENGTH_ERROR_MESSAGE);
        }
    }
}
