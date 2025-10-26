package racingcar.validator;

public class RacingCountValidator {
    private static final int MIN_RACING_COUNT = 1;

    public static void validate(int count) {
        if (count < MIN_RACING_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public static int parse(String input) {
        try {
            int count = Integer.parseInt(input);
            validate(count);
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}

