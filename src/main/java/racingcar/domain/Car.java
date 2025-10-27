package racingcar.domain;

import racingcar.util.CarMoveRandomGenerator;

import static racingcar.util.InputCarNameValidator.validateCarNameToken;

public class Car {
    private static final int MOVE_CONDITION = 4;

    private final String name;
    private int distance = 0;

    public Car(String name) {
        validateCarNameToken(name);
        this.name = name;
    }

    public void move() {
        int number = CarMoveRandomGenerator.generate();
        if (number >= MOVE_CONDITION) {
            distance++;
        }
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }
}
