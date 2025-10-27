package racingcar.domain;

public class TryCount {
    private static final int MIN_TRY_COUNT = 1;     // 최소 시도 횟수
    private final int count;

    public TryCount(String input) {
        int validatedCount = validateNumeric(input);
        validatePositiveNumber(validatedCount);
        this.count = validatedCount;
    }

    /**
     * 입력값이 숫자인지 검증하기
     */
    private int validateNumeric(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수를 숫자로 입력해주세요.");
        }
    }

    /**
     * 입력값이 1 이상인지 검증하기
     */
    private void validatePositiveNumber(int count) {
        if (count < MIN_TRY_COUNT) {
            throw new IllegalArgumentException("1 이상의 시도 횟수를 입력해주세요.");
        }
    }

    public int getCount() {
        return count;
    }
}
