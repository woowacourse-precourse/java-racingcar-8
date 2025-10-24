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
    private static final int NAME_MIN_LENGTH = 1;
    private static final int NAME_MAX_LENGTH = 5;

    public void validate(List<String> carNames) throws IllegalArgumentException {
        for (String name : carNames) {
            validateLength(name.length());
        }
        validateDuplicate(carNames);
    }

    private void validateLength(int length) {
        if (length < NAME_MIN_LENGTH || length > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_LENGTH);
        }
    }

    private void validateDuplicate(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>(carNames);
        if (uniqueNames.size() != carNames.size()) {
            throw new IllegalArgumentException(DUPLICATE_CAR_NAME);
        }
    }
}
