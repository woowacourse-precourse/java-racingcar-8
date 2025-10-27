package racingcar.domain.car;

public class Position implements Comparable<Position> {
    private final int value;

    private Position(int position) {
        this.value = position;
    }

    public static Position init() {
        return new Position(0);
    }

    public Position move(int movement) {
        return new Position(value + movement);
    }

    public int value() {
        return value;
    }

    @Override
    public int compareTo(Position other) {
        return Integer.compare(this.value, other.value);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Position position = (Position) other;
        return value == position.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}
