package racingcar.utils;

public class TryCountValidator {
    private TryCountValidator() {}

    public static void validate(String input) {
        if (!isNumeric(input)) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        int count = Integer.parseInt(input);

        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    private static boolean isNumeric(String input) {
        return input != null && input.matches("\\d+");
    }
}
