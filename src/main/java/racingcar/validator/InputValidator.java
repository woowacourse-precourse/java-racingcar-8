package racingcar.validator;

import java.util.List;
import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;

public class InputValidator {
    private static final int MAX_NAME_LENGTH = 5;

    public static void validateCarNames(String carNamesInput) {
        validateNotBlank(carNamesInput, "자동차 이름을 입력해야 합니다.");

        String[] names = carNamesInput.split(",");
        validateNameDuplication(names);

        for (String name : names) {
            String trimmedName = name.trim();
            if (trimmedName.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
            if (trimmedName.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }
    }

    public static int validateAttemptCount(String attemptCountInput) {
        validateNotBlank(attemptCountInput, "시도 횟수를 입력해야 합니다.");
        // 무언가를 입력한 경우
        try {
            int count = Integer.parseInt(attemptCountInput);
            // 1 이상의 양수인지 검증
            validatePositiveNumber(count);
            return count;
        } catch (NumberFormatException e) {
            // 소수 혹은 문자인 경우
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
    }

    private static void validateNameDuplication(String[] names) {
        List<String> nameList = Arrays.asList(names);
        Set<String> nameSet = new HashSet<>(nameList);
        if (nameList.size() != nameSet.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    // 공백 검사
    private static void validateNotBlank(String input, String errorMessage) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    // 0 이하의 시도횟수 입력시 검증
    private static void validatePositiveNumber(int number) {
        if (number < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }

}