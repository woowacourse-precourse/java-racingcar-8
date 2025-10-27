package main.java.racingcar;

import java.util.HashSet;
import java.util.Set;

public class InputValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String DELIMITER = ",";

    public static String[] validateAndParseCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름을 입력해주세요.");
        }

        String[] names = input.split(DELIMITER);
        validateCarNames(names);
        return names;
    }

    private static void validateCarNames(String[] names) {
        validateNotEmpty(names);
        validateNameLength(names);
        validateDuplicateNames(names);
    }

    private static void validateNotEmpty(String[] names) {
        for (String name : names) {
            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException("[ERROR] 자동차 이름은 빈 값일 수 없습니다.");
            }
        }
    }

    private static void validateNameLength(String[] names) {
        for (String name : names) {
            if (name.trim().length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("[ERROR] 자동차 이름은 5자 이하만 가능합니다.");
            }
        }
    }

    private static void validateDuplicateNames(String[] names) {
        Set<String> nameSet = new HashSet<>();
        for (String name : names) {
            if (!nameSet.add(name.trim())) {
                throw new IllegalArgumentException("[ERROR] 자동차 이름은 중복될 수 없습니다.");
            }
        }
    }

    public static int validateAndParseTrialCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("[ERROR] 시도 횟수는 1 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 숫자여야 합니다.");
        }
    }
}