package racingcar;

public class Attempts {
    private final int value;

    public Attempts(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException();
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}