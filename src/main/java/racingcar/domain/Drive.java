package racingcar.domain.move;

import racingcar.domain.generator.RandomValueGenerator;
import racingcar.domain.car.Car;

public class Drive implements MoveStrategy {

    private static final int FORWARD_CONDITION = 4;

    @Override
    public void move(Car car) {
        if (generateRandomValue() >= FORWARD_CONDITION) {
            car.moveForward();
        }
    }

    private int generateRandomValue() {
        return RandomValueGenerator.generate();
    }
}