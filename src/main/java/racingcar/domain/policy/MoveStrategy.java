package racingcar.domain.policy;

import racingcar.domain.entity.Car;

@FunctionalInterface
public interface MoveStrategy {

    boolean canMove(Car car);
}
