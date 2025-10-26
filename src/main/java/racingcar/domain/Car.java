package racingcar.domain;

import racingcar.util.RandomNumberGenerator;

public class Car {
    private final CarName name;
    private int position;

    public Car(CarName name) {
        this.name = name;
        position = 0;
    }

    public void move() {
        if (RandomNumberGenerator.generate() >= 4) {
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
