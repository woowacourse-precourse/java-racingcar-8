package racingcar.validation;

import java.util.List;
import racingcar.message.ExceptionMessage;

public class CarValidator {

    private final static int MAX_NAME_LENGTH = 5;
    private final static int MIN_CAR_COUNT = 2;
    private final static String ALPHANUMERIC_PATTERN = "^[a-zA-Z0-9]+$";

    public static void validate(List<String> carNames) {
        carCount(carNames);
        carNameFormat(carNames);
    }

    public static void carNameFormat(List<String> carNames) {
        for (String name : carNames) {
            InputValidator.lengthLimit(name, MAX_NAME_LENGTH, ExceptionMessage.INVALID_NAME_LENGTH.getMessage()); // 이름은 5자 이하인지 검증.
            InputValidator.patternMatch(name, ALPHANUMERIC_PATTERN, ExceptionMessage.INVALID_CHARACTER.getMessage());
        }
    }

    public static void carCount(List<String> carNames) {
        InputValidator.minimumCount(carNames, MIN_CAR_COUNT, ExceptionMessage.INSUFFICIENT_CAR_COUNT.getMessage());
    }


}
