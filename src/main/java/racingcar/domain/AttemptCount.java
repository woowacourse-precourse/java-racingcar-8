package racingcar.domain;

public class AttemptCount {
    private static final int MIN_COUNT = 1;

    private final int value;

    public AttemptCount(int value) {
        validateCount(value);
        this.value = value;
    }

    private void validateCount(int count) {
        if (count < MIN_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public int getValue() {
        return value;
    }
}