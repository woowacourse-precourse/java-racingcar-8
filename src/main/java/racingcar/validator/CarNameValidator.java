package racingcar.validator;

import java.util.Arrays;
import java.util.List;

public class CarNameValidator {
    private final static int CAR_NAME_LENGTH_LIMIT = 5;
    private final static String CAR_NAME_NOT_BLANK_ERROR = "자동차 이름은 비어있을 수 없습니다.";
    private final static String CAR_NAME_LENGTH_ERROR = "자동차 이름은 5자 이하여야 합니다.";

    public static void validate(String carNames) {
        if (carNames == null || carNames.isBlank()) {
            throw new IllegalArgumentException(CAR_NAME_NOT_BLANK_ERROR);
        }
        String[] names = carNames.split(",");
        validateEachCarName(names);
    }

    private static void validateEachCarName(String[] names) {
        for (String name : names) {
            name = name.trim();
            if (name.isBlank()) {
                throw new IllegalArgumentException(CAR_NAME_NOT_BLANK_ERROR);
            }
            if (name.length() > CAR_NAME_LENGTH_LIMIT) {
                throw new IllegalArgumentException(CAR_NAME_LENGTH_ERROR);
            }
        }
    }
}
