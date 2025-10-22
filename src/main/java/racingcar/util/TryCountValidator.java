package racingcar.domain;

public final class TryCountValidator {

    private TryCountValidator() {}

    public static int validateTryCount(String input) {
        int count = parseInputAsNumber(input);
        validateIsPositive(count);
        return count;
    }

    private static int parseInputAsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자로만 입력해야 합니다.");
        }
    }

    private static void validateIsPositive(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 0보다 커야 합니다.");
        }
    }
}