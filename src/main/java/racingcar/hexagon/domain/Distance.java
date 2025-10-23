package racingcar.hexagon.domain;

public record Distance(long value) implements Comparable<Distance> {
    public static final Distance ZERO = new Distance(0);

    public static Distance of(long value) {
        return new Distance(value);
    }

    public Distance {
        assertPositive(value);
    }

    public Distance increase() {
        return new Distance(value + 1);
    }

    @Override
    public int compareTo(Distance other) {
        return Long.compare(value, other.value);
    }

    private void assertPositive(long value) {
        if (value < 0) {
            throw new IllegalArgumentException("이동거리는 0또는 양수이어야 합니다");
        }
    }
}
