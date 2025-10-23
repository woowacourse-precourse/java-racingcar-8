package racingcar.hexagon.domain;

public record Round(long value) {
    public static final Round ZERO = new Round(0);

    public static Round of(long value) {
        return new Round(value);
    }

    public Round {
        assertPositive(value);
    }

    public Round increase() {
        return new Round(value + 1);
    }

    private void assertPositive(long value) {
        if (value < 0) {
            throw new IllegalArgumentException("차수는 0또는 양수이어야 합니다");
        }
    }
}
