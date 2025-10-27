package racingcar.domain;

public class Car {
    private final Name name;
    private int position = 0;

    private Car(Name name) {
        this.name = name;
    }

    public static Car of(String rawName) {
        return new Car(Name.of(rawName));
    }

    public void moveIf(MoveStrategy strategy) {
        if (strategy.movable()) {
            position += 1;
        }
    }

    public int position() {
        return position;
    }

    public String name() {
        return name.value();
    }

    public String snapshot() {
        return name() + " : " + "-".repeat(position);
    }
}
