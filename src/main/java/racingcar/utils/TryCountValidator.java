package racingcar.utils;

public class TryCountValidator {

    private TryCountValidator() {}

    public static int validateAndConvert(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 입력되어야 합니다.");
        }

        int tryCount = convertToNumber(input);
        validatePositive(tryCount);

        return tryCount;
    }

    private static int convertToNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다. (입력: " + input + ")");
        }
    }

    private static void validatePositive(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 양수여야 합니다.");
        }
    }
}
