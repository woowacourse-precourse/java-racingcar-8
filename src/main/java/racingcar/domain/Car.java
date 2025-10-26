package racingcar.domain;

import racingcar.util.Validator;

public class Car {
    private static final int MOVE_CONDITION = 4;

    private final String name;
    private int position;

    public Car(String name) {
        Validator.validateCarName(name);
        this.name = name;
        this.position = 0;
    }

    public void move(int randomNumber) {
        if (randomNumber >= MOVE_CONDITION) {
            this.position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public boolean isAtPosition(int maxPosition) {
        return this.position == maxPosition;
    }

    public String getProgressBar() {
        return name + " : " + "-".repeat(position);
    }
}
