package racingcar.domain.value;

public class Rounds {
    private final int value;

    public Rounds(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("시도할 회수는 1 이상이어야 합니다.");
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}