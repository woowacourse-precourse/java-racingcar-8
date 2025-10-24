package racingcar.input;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.exception.ErrorMessage;

public class CarNameValidator {
    private static final int MAX_LENGTH = 5;

    public static void validateLength(String name) {
        if (name.isEmpty() || name.length() > MAX_LENGTH) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NAME_LENGTH.getMessage());
        }
    }

    public static void validateDuplicate(List<String> carNames) {
        Set<String> set = new HashSet<>(carNames);
        if (set.size() != carNames.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_CAR_NAME.getMessage());
        }
    }
}
