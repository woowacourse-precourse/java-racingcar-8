package racingcar.model;

import racingcar.utils.CarNameValidator;
import racingcar.utils.RandomGenerator;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void tryMove() {
        int randomNumber = RandomGenerator.generate();
        if (randomNumber >= 4) {
            move();
        }
    }

    public void move() {
        position++;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(position);
    }
}
