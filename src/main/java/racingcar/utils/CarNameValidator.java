package racingcar.utils;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CarNameValidator {

    private static final int MAX_NAME_LENGTH = 5;
    private static final String SEPARATOR = ",";

    public static List<String> validateAndSplit(String carNamesInput) {
        if (carNamesInput == null || carNamesInput.trim().isEmpty()) {
            throw new IllegalArgumentException("입력된 자동차 이름이 없습니다.");
        }

        List<String> names = Arrays.asList(carNamesInput.split(SEPARATOR, -1));

        validateNameLength(names);
        validateEmptyName(names);
        validateDuplicateName(names);

        return names;
    }

    private static void validateNameLength(List<String> names) {
        for (String name : names) {
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 " + MAX_NAME_LENGTH + "자 이하만 가능합니다");
            }
        }
    }

    private static void validateEmptyName(List<String> names) {
        if (names.stream().anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("자동차 이름은 공백이거나 비어있을 수 없습니다.");
        }
    }

    private static void validateDuplicateName(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }
}
