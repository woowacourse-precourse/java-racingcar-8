package racingcar.model;

public record CarPosition(int value) {

    public CarPosition(int value) {
        this.value = value;
    }

    public CarPosition increment() {
        return new CarPosition(this.value + 1);
    }
}
