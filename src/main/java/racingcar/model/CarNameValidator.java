package racingcar.model;

import java.util.List;
import racingcar.constants.GameConstants;

public final class CarNameValidator {

    private CarNameValidator() {
    }

    public static void validate(List<String> names) {
        validateLength(names);
        validateDuplicate(names);
    }

    private static void validateLength(List<String> names) {
        for (String name : names) {
            if (name == null || name.trim().isEmpty() || name.trim().length() > GameConstants.MAX_NAME_LENGTH) {
                throw new IllegalArgumentException(
                        "이름은 공백인 아닌 " + GameConstants.MIN_NAME_LENGTH + "~" + GameConstants.MAX_NAME_LENGTH
                                + "자의 문자열입니다.");
            }
        }
    }

    private static void validateDuplicate(List<String> names) {
        long distinctCount = names.stream().distinct().count();
        if (distinctCount != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }
}
