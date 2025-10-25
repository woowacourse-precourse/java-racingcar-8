package racingcar.util;

import java.util.List;

public class Validator {
    private final static int MAX_CAR_NAME_LENGTH = 5;
    private final static int MIN_TRIAL_COUNT = 1;

    public void validateCarName(List<String> carNames) {
        for (String carName : carNames) {
            if (carName.length() > MAX_CAR_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
            }
            if (carName.isBlank()) {
                throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
            }
        }
    }

    public void validateTrialCount(long trialCount) {
        if (trialCount < MIN_TRIAL_COUNT) {
            throw new IllegalArgumentException("시도할 횟수로는 양의 정수만 입력할 수 있습니다.");
        }
    }
}
