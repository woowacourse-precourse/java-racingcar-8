package racingcar.domain;

import racingcar.util.Validators;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        Validators.validateName(name);
        this.name = name.trim();
    }

    public void forward() {
        position += 1;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
