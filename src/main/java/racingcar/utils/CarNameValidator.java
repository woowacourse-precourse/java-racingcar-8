package racingcar.utils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CarNameValidator {
    private static final int MAX_NAME_LENGTH = 5;

    private CarNameValidator() {}

    public static void validate(List<String> names) {
        checkEmptyNames(names);
        checkNameLength(names);
        checkDuplicateNames(names);
    }

    public static void validateDuplicateNames(String[] names) {
        Set<String> uniqueNames = new HashSet<>();
        for (String name : names) {
            String trimmed = name.trim();
            if (!uniqueNames.add(trimmed)) {
                throw new IllegalArgumentException("중복된 자동차 이름이 있습니다: " + trimmed);
            }
        }
    }

    private static void checkEmptyNames(List<String> names) {
        for (String name : names) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
            }
        }
    }

    private static void checkNameLength(List<String> names) {
        for (String name : names) {
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다: " + name);
            }
        }
    }

    private static void checkDuplicateNames(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("중복된 자동차 이름이 존재합니다.");
        }
    }
}
