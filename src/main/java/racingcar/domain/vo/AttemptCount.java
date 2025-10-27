package racingcar.domain.vo;

public final class AttemptCount {
    private final int value;

    public AttemptCount(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("경주 횟수는 양의 정수여야 합니다.");
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}