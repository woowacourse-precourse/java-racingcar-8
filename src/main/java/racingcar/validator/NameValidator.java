package racingcar.validator;

import java.util.List;

public class NameValidator {

    private static final Integer MAX_LENGTH_OF_NAME = 5;

    private NameValidator() {
    }

    public static void validate(List<String> names) {
        validateEmptyName(names);
        validateNameLength(names);
    }


    private static void validateEmptyName(List<String> names) {
        for (String name : names) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("이름은 필수값입니다.");
            }
        }
    }

    private static void validateNameLength(List<String> names) {
        for (String name : names) {
            if (name.length() > MAX_LENGTH_OF_NAME) {
                throw new IllegalArgumentException("이름은 5자 이하만 가능합니다.");
            }
        }
    }
}
