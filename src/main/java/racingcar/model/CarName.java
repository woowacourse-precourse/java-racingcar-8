package racingcar.model;

public final class CarName {
    private final String value;

    public CarName(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
