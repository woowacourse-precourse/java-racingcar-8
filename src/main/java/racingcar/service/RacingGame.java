package racingcar.service;

import racingcar.dto.Cars;
import racingcar.model.Car;

public class RacingGame {
    private final MoveStrategy moveStrategy;

    public RacingGame(MoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }

    public void executeRound(Cars cars) {
        for (Car car : cars) {
            tryMove(car);
        }
    }

    private void tryMove(Car car) {
        if (moveStrategy.canMove()) {
            car.increasePosition();
        }
    }
}
