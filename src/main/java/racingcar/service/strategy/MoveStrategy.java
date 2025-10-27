package racingcar.service.strategy;

import racingcar.entity.RacingCar;

public interface MoveStrategy {
    boolean canMove(RacingCar racingCar);
}
