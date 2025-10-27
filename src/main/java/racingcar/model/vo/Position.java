package racingcar.model.vo;

public record Position(int value) implements Comparable<Position> {
    public Position increase() {
        return new Position(value + 1);
    }

    @Override
    public int compareTo(Position other) {
        return Integer.compare(this.value, other.value);
    }
}
