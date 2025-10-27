package racingcar.validator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CarNameValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String NAME_SEPARATOR = ",";
    private static final String VALID_NAME_PATTERN = "^[a-zA-Z0-9가-힣]+$";

    public static List<String> validateAndParseCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }

        List<String> names = Arrays.stream(input.split(NAME_SEPARATOR))
                .map(String::trim)
                .collect(Collectors.toList());

        names.forEach(name -> {
            checkEmptyName(name);
            checkNameLength(name);
            checkSpecialCharacters(name);
        });

        validateDuplicateNames(names);
        return names;
    }

    private static void checkEmptyName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
    }

    private static void checkNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                String.format("자동차 이름은 %d자 이하여야 합니다. (입력: '%s')", MAX_NAME_LENGTH, name));
        }
    }

    private static void checkSpecialCharacters(String name) {
        if (!name.matches(VALID_NAME_PATTERN)) {
            throw new IllegalArgumentException(
                String.format("자동차 이름에 허용되지 않는 문자가 포함. (입력: '%s')", name));
        }
    }

    private static void validateDuplicateNames(List<String> names) {
        long distinctCount = names.stream().distinct().count();
        if (distinctCount != names.size()) {
            throw new IllegalArgumentException(
                String.format("중복된 자동차 이름이 있습니다. (입력: '%s')", String.join(", ", names)));
        }
    }
}