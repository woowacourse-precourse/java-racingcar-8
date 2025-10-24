package racingcar.service;

import racingcar.entity.RacingCar;

public interface MoveStrategy {
    boolean canMove(RacingCar racingCar);
}
