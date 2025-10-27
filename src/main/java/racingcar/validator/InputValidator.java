package racingcar.validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int MIN_ROUNDS = 1;
    private static final String DELIMITER = ",";

    public static void validateCarNames(String input) {
        validateNotEmpty(input);
        List<String> names = parseCarNames(input);
        validateNameLength(names);
        validateDuplicateNames(names);
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
        }
    }

    private static List<String> parseCarNames(String input) {
        String[] names = input.split(DELIMITER);
        return List.of(names).stream()
            .map(String::trim)
            .toList();
    }

    private static void validateNameLength(List<String> names) {
        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
            }
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
            }
        }
    }

    private static void validateDuplicateNames(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    public static void validateRounds(String input) {
        validateNotEmpty(input);
        int rounds = parseRounds(input);
        validatePositiveRounds(rounds);
    }

    private static int parseRounds(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static void validatePositiveRounds(int rounds) {
        if (rounds < MIN_ROUNDS) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public static List<String> parseToCarNames(String input) {
        return parseCarNames(input);
    }

    public static int parseToRounds(String input) {
        return parseRounds(input);
    }
}