package racingcar.domain;

import racingcar.validate.NameValidate;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        NameValidate.name(name);
        this.name = name;
    }

    public void move(MoveStrategy strategy) {
        if (strategy.move()) {
            position++;
        }
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
}
