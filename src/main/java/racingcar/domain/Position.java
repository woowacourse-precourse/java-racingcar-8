package racingcar.domain;

public class Position {
    private static final int DEFAULT_POSITION = 0;

    private final int value;

    public Position() {
        this(DEFAULT_POSITION);
    }

    public Position(int value) {
        this.value = value;
    }

    //현재 위치에서 1만큼 전진한 '새로운' Position 객체를 반환합니다.
    public Position move() {
        return new Position(this.value + 1);
    }

    // DTO 생성을 위해 값을 반환합니다.
    public int getValue() {
        return value;
    }

    // 두 위치를 비교하여 더 큰 위치를 반환합니다.
    public Position getGreater(Position other) {
        if (this.value > other.value) {
            return this;
        }
        return other;
    }

    // 다른 위치와 같은지 비교합니다.
    public boolean isSameAs(Position other) {
        return this.value == other.value;
    }

    public boolean isGreaterThan(Position other) {
        if (other == null) {
            return false;
        }
        return this.value > other.value;
    }
}
