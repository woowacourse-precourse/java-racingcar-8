package racingcar.validation;

public class AttemptCountValidator {

    private static final int MIN_ATTEMPT_COUNT = 1;

    public static void validateAttemptCountString(String input) {
        validateInputNotNull(input);
        validateInputNotEmpty(input);
        validateInputIsNumeric(input);
        
        int attemptCount = Integer.parseInt(input.trim());
        validateAttemptCount(attemptCount);
    }

    public static void validateAttemptCount(int attemptCount) {
        if (attemptCount < MIN_ATTEMPT_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    private static void validateInputNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("시도 횟수는 null일 수 없습니다.");
        }
    }

    private static void validateInputNotEmpty(String input) {
        if (input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static void validateInputIsNumeric(String input) {
        try {
            Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
