package racingcar.model;

import java.util.List;

public final class CarNameValidator {

    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;

    private CarNameValidator() {
    }

    public static void validate(List<String> names) {
        validateLength(names);
        validateDuplicate(names);
    }

    private static void validateLength(List<String> names) {
        for (String name : names) {
            int length = name == null ? 0 : name.trim().length();
            if (length < MIN_NAME_LENGTH || length > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException(
                        "이름은 공백이 아닌 " + MIN_NAME_LENGTH + "~" + MAX_NAME_LENGTH + "자여야 합니다."
                );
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
