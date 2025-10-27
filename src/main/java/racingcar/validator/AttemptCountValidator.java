package racingcar.validator;

public class AttemptCountValidator {

    private AttemptCountValidator() {
    }

    public static void validate(String rawCount) {
        int count = parseInt(rawCount);

        if (count < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }

    private static int parseInt(String rawCount) {
        try {
            return Integer.parseInt(rawCount.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}