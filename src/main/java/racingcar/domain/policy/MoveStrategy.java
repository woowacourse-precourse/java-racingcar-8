package racingcar.domain.policy;

import racingcar.domain.entity.Car;

public interface MoveStrategy {

    boolean canMove(Car car);
}
