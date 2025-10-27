package racingcar.domain;

public class Car {
    private final CarName name;
    private int position;

    private Car(CarName name, int position) {
        if (position < 0) throw new IllegalArgumentException("position < 0");
        this.name = name;
        this.position = position;
    }

    public static Car of(CarName name) {
        return new Car(name, 0);
    }

    public void moveIf(MovePolicy policy) {
        if (policy.canMove()) {
            this.position++;
        }
    }

    public CarName name() { return name; }
    public int position() { return position; }

    @Override public String toString() {
        return name.value() + " : " + "-".repeat(position);
    }
}
