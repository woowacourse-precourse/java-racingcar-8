package racingcar.validator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class InputValidator {
    private InputValidator() {
    }

    public static void validateInput(String input) {
        String[] names = input.split(",");
        validateNamesNotEmpty(names);
        validateNamesNoDuplicates(names);
    }

    // 이름이 비어있는지 확인
    private static void validateNamesNotEmpty(String[] names) {
        boolean hasEmptyName = Arrays.stream(names)
                .anyMatch(String::isEmpty);

        if (hasEmptyName) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }
    }

    // 이름 중복 확인
    private static void validateNamesNoDuplicates(String[] names) {
        Set<String> carSet = new HashSet<>(Arrays.asList(names));

        if (carSet.size() != names.length) {
            throw new IllegalArgumentException("중복된 자동차 이름이 있습니다.");
        }
    }

    public static void validateTryCount(String input) {
        validateTryCountNotEmpty(input);
        int tryCount = validateTryCountIsNumber(input);
        validateTryCountIsPositive(tryCount);
    }

    // 시도 횟수가 비어있는지 확인
    private static void validateTryCountNotEmpty(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수가 입력되지 않았습니다.");
        }
    }

    // 시도 횟수가 숫자인지 확인 (및 변환)
    private static int validateTryCountIsNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력값이 숫자가 아닙니다.");
        }
    }

    // 시도 횟수가 1 이상인지 확인
    private static void validateTryCountIsPositive(int tryCount) {
        if (tryCount < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
