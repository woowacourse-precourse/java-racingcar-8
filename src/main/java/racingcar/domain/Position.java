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

    public int getValue() {
        return value;
    }

    public Position getGreater(Position other) {
        boolean isOtherGreater = other.isGreaterThanValue(value);
        if (isOtherGreater) {
            return other;
        }
        return this;
    }

    public boolean isSameAs(Position other) {
        return other.isSameAsValue(value);
    }

    public boolean isGreaterThan(Position other) {
        if (other == null) {
            return false;
        }
        return this.value > other.value;
    }

    boolean isGreaterThanValue(int otherValue) {
        return value > otherValue;
    }

    // Position 내부에서만 비교를 위해 사용
    boolean isSameAsValue(int otherValue) {
        return value == otherValue;
    }
}
