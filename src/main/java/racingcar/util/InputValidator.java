package racingcar.util;

import java.util.List;

public class InputValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_ATTEMPT_COUNT = 1;

    public void ValidateCarName(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("차량 이름이 제공되지 않았습니다.");
        }

        for (String carName : carNames) {
            if (carName.isBlank() || carName.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException(
                        String.format("차량 이름은 1자 이상 5자 이내의 공백이 아닌 문자여야 합니다. 현재 차량 이름: %s, 길이: %d",
                                carName, carName.length()));
            }
        }
    }

    public void ValidateAttemptCount(int count) {
        if (count < MIN_ATTEMPT_COUNT) {
            throw new IllegalArgumentException(
                    String.format("시도 횟수는 %d회 이상이여야 합니다. 현재 시도 횟수: %d",
                            MIN_ATTEMPT_COUNT, count));
        }
    }
}
