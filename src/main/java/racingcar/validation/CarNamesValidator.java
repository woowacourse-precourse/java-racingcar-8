package racingcar.validation;

import java.util.List;

public class CarNamesValidator {

    private static final int MAX_CAR_NAME_LENGTH = 5;

    public static void validateCarNames(List<String> carNames) {

        // 우선 전체 List가 비어있지 않은지 검증
        validateCarNamesListNotEmpty(carNames);
        // 각각의 자동차 이름을 검증
        validateEachCarName(carNames);

    }

    private static void validateEachCarName(List<String> carNames) {

        carNames.forEach(CarNamesValidator::validateCarName);

    }

    private static void validateCarName(String carName) {

        validateCarNameNotNull(carName);

        validateCarNameNotEmpty(carName);

        validateCarNameLength(carName);
    }

    private static void validateCarNamesListNotEmpty(List<String> carNames) {

        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 최소 1개 이상이어야 합니다.");
        }

    }

    private static void validateCarNameNotNull(String carName) {

        if (carName == null) {
            throw new IllegalArgumentException("자동차 이름은 null일 수 없습니다.");
        }

    }

    private static void validateCarNameNotEmpty(String carName) {

        if (carName.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }

    }

    private static void validateCarNameLength(String carName) {

        if (carName.length() > MAX_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }

    }
}