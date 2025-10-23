package racingcar.domain;

public record Position(int position) implements Comparable<Position> {

    public Position {
        if (position < 0) {
            throw new IllegalArgumentException(
                    String.format("위치 값은 0보다 커야 합니다")
            );
        }
    }

    public Position move() {
        return new Position(this.position + 1);
    }

    @Override
    public int compareTo(Position other) {
        return Integer.compare(this.position, other.position); // 오름차순
    }
}
