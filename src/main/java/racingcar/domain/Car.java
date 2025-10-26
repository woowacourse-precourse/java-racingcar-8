package racingcar.domain;

import racingcar.domain.exception.CarNameLengthExceededException;
import racingcar.domain.exception.EmptyCarNameException;

public class Car {
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int step = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getStep() {
        return step;
    }

    public void move(int randomNumber) {
        if (randomNumber >= MOVE_THRESHOLD) {
            ++step;
        }
    }

    public String getProgress() {
        return name + " : " + "-".repeat(step);
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new EmptyCarNameException();
        }
        if (name.length() > 5) {
            throw new CarNameLengthExceededException(name);
        }
    }
}