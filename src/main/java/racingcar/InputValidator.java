package racingcar;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputValidator {

    private static final String DELIMITER = ",";

    public static List<String> parseCarNames(String input) {
        validateNotEmpty(input);
        List<String> names = Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toList();
        validateCarNames(names);
        return names;
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("입력값이 비어있습니다.");
        }
    }

    private static void validateCarNames(List<String> names) {
        validateNoDuplicates(names);
        validateAllNamesNotEmpty(names);
    }

    private static void validateNoDuplicates(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("중복된 자동차 이름이 있습니다.");
        }
    }

    private static void validateAllNamesNotEmpty(List<String> names) {
        if (names.stream().anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("빈 자동차 이름이 있습니다.");
        }
    }

    public static int parseAttemptCount(String input) {
        validateNotEmpty(input);
        try {
            int count = Integer.parseInt(input.trim());
            validatePositiveNumber(count);
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static void validatePositiveNumber(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}