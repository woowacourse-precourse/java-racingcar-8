package racingcar.validator;

// 시도 횟수의 유효성을 검증하는 클래스
public class RacingCountValidator {
    private static final int MIN_RACING_COUNT = 1;

    // 시도 횟수가 1 이상인지 검증
    public static void validate(int count) {
        if (count < MIN_RACING_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    // 문자열을 정수로 변환하고 유효성 검증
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

