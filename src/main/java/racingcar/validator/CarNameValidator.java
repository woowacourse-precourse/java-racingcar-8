package racingcar.validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CarNameValidator {
    private static final int MAX_NAME_LENGTH = 5;

    private CarNameValidator() {
    }

    public static void validate(String name) {
        validateNotEmpty(name);
        validateMaxLength(name);
    }

    public static void validateAll(String[] names) {
        for (String name : names) {
            validate(name);
        }
        validateNoDuplicates(names);
    }

    private static void validateNotEmpty(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    private static void validateMaxLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
    }

    private static void validateNoDuplicates(String[] names) {
        Set<String> uniqueNames = new HashSet<>(List.of(names));
        if (uniqueNames.size() != names.length) {
            throw new IllegalArgumentException();
        }
    }
}