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

    @Override
    public int compareTo(Position other) {
        return Integer.compare(this.value, other.value);
    }
}
