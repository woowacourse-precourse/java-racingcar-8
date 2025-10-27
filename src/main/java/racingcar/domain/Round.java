package racingcar.domain;

public class Round {
    private static final int MIN_ROUND_COUNT = 1;
    private static final String MIN_COUNT_ERROR_MESSAGE = "시도 횟수는 최소 1이상의 값만 가능합니다.";

    private final int count;

    public Round(int count) {
        validatePositiveValue(count);
        this.count = count;
    }

    private void validatePositiveValue(int count) {
        if (count < MIN_ROUND_COUNT) {
            throw new IllegalArgumentException(MIN_COUNT_ERROR_MESSAGE);
        }
    }

    public int getCount() {
        return count;
    }
}
