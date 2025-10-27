package racingcar.domain;

import racingcar.util.Validations;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        Validations.validateSingleName(name);
        this.name = name.trim();
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    public void moveIf(MoveStrategy strategy) {
        if (strategy.movable()) {
            position++;
        }
    }

    public String dash() {
        return "-".repeat(position);
    }
}
