package racingcar.domain.vo;

public final class Position {
    private final int value;

    public Position(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("위치는 음수일 수 없습니다.");
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public Position advance() {
        return new Position(value + 1);
    }
}
