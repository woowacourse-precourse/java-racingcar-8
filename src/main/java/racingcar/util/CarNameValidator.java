package racingcar.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.enums.ExceptionMessages;

/**
 * CarNameValidator 클래스는 자동차 이름의 유효성을 검사하는 기능을 제공합니다.
 * 이 클래스는 자동차 이름의 길이와 중복 여부에 대한 검증 로직을 포함합니다.
 */
public class CarNameValidator {
    private static final String INVALID_CAR_NAME_LENGTH = ExceptionMessages.INVALID_CAR_NAME_LENGTH.getMessage();
    private static final String DUPLICATE_CAR_NAME = ExceptionMessages.DUPLICATE_CAR_NAME.getMessage();

    public void verifyCarNames(List<String> carNames) throws IllegalArgumentException {
        for (String name : carNames) {
            verifyCarNamesLength(name.length());
        }
        verifyCarNamesDuplicate(carNames);
    }

    private void verifyCarNamesLength(int length) {
        if (length < 1 || length > 5) { // 5 부분 후에 리팩토링 필요
            throw new IllegalArgumentException(INVALID_CAR_NAME_LENGTH);
        }
    }

    private void verifyCarNamesDuplicate(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>(carNames);
        if (uniqueNames.size() != carNames.size()) {
            throw new IllegalArgumentException(DUPLICATE_CAR_NAME);
        }
    }
}
