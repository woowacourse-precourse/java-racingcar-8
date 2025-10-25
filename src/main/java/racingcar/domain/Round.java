package racingcar.domain;

public class Round {

    private final int value;

    public Round(int value) {
        validate(value);
        this.value = value;
    }

    private void validate(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public int value() {
        return value;
    }
}
