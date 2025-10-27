package racingcar.model;

public record CarPosition(int value) {
    private final static int INCREMENT_AMOUNT = 1;

    public CarPosition(int value) {
        this.value = value;
    }

    public CarPosition increment() {
        return new CarPosition(this.value + INCREMENT_AMOUNT);
    }
}
