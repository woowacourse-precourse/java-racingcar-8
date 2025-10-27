package racingcar;

public class InputValidator {
    private static final String CAR_NAMES_REGEX = "^([a-zA-Z]{1,5})(,[a-zA-Z]{1,5})*$";

    public static void validateCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해 주세요.");
        }
        if (!input.matches(CAR_NAMES_REGEX)) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 구분된 1~5자 영문자의 이름이어야 합니다.");
        }
    }

    public static void validateTryCount(String input) {
        int count = parseTryCount(input);
        checkTryCountPositive(count);
    }

    private static int parseTryCount(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수로 입력해야 합니다.");
        }
    }

    private static void checkTryCountPositive(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
