package racingcar.domain.entity;

import racingcar.util.Validator;

public class Car {

    private final String name;
    private int position;

    public Car(String name) {
        Validator.validateName(name);
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public int getPosition() {
        return this.position;
    }

    public void moveIf(boolean canMove) {
        if (canMove) {
            this.position++;
        }
    }
}
