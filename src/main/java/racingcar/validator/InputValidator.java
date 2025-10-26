package racingcar.validator;

import java.util.List;

public class InputValidator {
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final int MIN_ATTEMPT_COUNT = 1;

    public void validateCarNames(List<String> carNames) {
        validateCarNamesNotEmpty(carNames);
        validateEachCarName(carNames);
    }

    public void validateAttemptCount(int attemptCount) {
        if (attemptCount < MIN_ATTEMPT_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    private void validateCarNamesNotEmpty(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 최소 1개 이상 입력해야 합니다.");
        }
    }

    private void validateEachCarName(List<String> carNames) {
        for (String carName : carNames) {
            validateCarName(carName);
        }
    }

    private void validateCarName(String carName) {
        validateCarNameNotEmpty(carName);
        validateCarNameLength(carName);
    }

    private void validateCarNameNotEmpty(String carName) {
        if (carName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
        }
    }

    private void validateCarNameLength(String carName) {
        if (carName.length() > MAX_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }
}

