package racingcar.domain;

public class Position {
    private final int value;

    public Position(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("위치는 0 이상이어야 합니다.");
        }
        this.value = value;
    }

    public Position move() {
        return new Position(value + 1);
    }

    public int getValue() {
        return value;
    }

    public String getDisplayString() {
        return "-".repeat(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position position = (Position) obj;
        return value == position.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }

    @Override
    public String toString() {
        return "Position{" + "value=" + value + '}';
    }
}
