package racingcar.domain;

import racingcar.strategy.MoveStrategy;
import racingcar.validator.NameValidator;

public final class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        NameValidator.validate(name);
        this.name = name;
    }

    public void move(MoveStrategy strategy) {
        if (strategy.moveable()) {
            position++;
        }
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }
}
