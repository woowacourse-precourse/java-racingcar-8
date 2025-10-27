package racingcar.util;

import java.util.regex.Pattern;

public class InputTryCountValidator {

    private static final String INTEGER_PATTERN = "^-?[0-9]+$";

    public static int validateTryCount(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }

        if (!Pattern.matches(INTEGER_PATTERN, input)) {
            throw new IllegalArgumentException("시도 횟수는 정수만 입력할 수 있습니다.");
        }

        long longValue;
        try {
            longValue = Long.parseLong(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수가 너무 큽니다.");
        }

        if (longValue > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("시도 횟수가 너무 큽니다.");
        }

        int number = (int) longValue;

        if (number <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1이상의 값이어야 합니다.");
        }

        return number;
    }
}
