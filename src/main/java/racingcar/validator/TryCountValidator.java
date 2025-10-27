package racingcar.validator;

public class TryCountValidator {
    private static final int MIN_TRY_COUNT = 1;
    private static final int MAX_TRY_COUNT = 100;

    public static int validateAndParseTryCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }

        try {
            int tryCount = Integer.parseInt(input.trim());
            validateRange(tryCount);
            return tryCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                String.format("시도 횟수는 숫자여야 합니다. (입력: '%s')", input.trim()));
        }
    }

    private static void validateRange(int tryCount) {
        if (tryCount < MIN_TRY_COUNT || tryCount > MAX_TRY_COUNT) {
            throw new IllegalArgumentException(
                String.format("시도 횟수는 %d에서 %d 사이여야 합니다. (입력: %d)", MIN_TRY_COUNT, MAX_TRY_COUNT, tryCount));
        }
    }
}