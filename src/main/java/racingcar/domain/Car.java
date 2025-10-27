package racingcar.domain;

import racingcar.util.RandomNumberGenerator;

public class Car {
    private static final int MINIMUM_MOVE_NUMBER = 4;

    private final CarName name;
    private int position;

    public Car(CarName name) {
        this.name = name;
        position = 0;
    }

    public void move() {
        if (RandomNumberGenerator.generate() >= MINIMUM_MOVE_NUMBER) {
            position++;
        }
    }

    public String getName() {
        return name.getName();
    }

    public int getPosition() {
        return position;
    }
}
