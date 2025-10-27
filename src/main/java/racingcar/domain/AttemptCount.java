package racingcar.domain;

public class AttemptCount {
    private final int value;
    private AttemptCount(int value) { this.value = value; }

    public static AttemptCount of(int v) {
        if (v <= 0) throw new IllegalArgumentException("count must be > 0");
        return new AttemptCount(v);
    }

    public int value() { return value; }
}
