package racingcar;

import java.util.List;
import java.util.regex.Pattern;

public class InputValidator {
    private static final Pattern BLANK_PATTERN = Pattern.compile("^\\s*$");

    public static List<String> validateCarNames(String input) {
        if (isBlank(input)) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }

        String[] names = input.split(",");
        List<String> nameList = List.of(names);

        for (String name : nameList) {
            validateCarName(name.trim());
        }

        return nameList;
    }

    private static void validateCarName(String name) {
        if (isBlank(name)) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }

    public static int validateAttemptCount(String input) {
        if (isBlank(input)) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }

        int attemptCount = parseInt(input);

        if (attemptCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return attemptCount;
    }

    private static boolean isBlank(String input) {
        return input == null || BLANK_PATTERN.matcher(input).matches();
    }

    private static int parseInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}