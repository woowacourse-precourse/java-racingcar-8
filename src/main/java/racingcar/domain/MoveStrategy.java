package racingcar.domain.move;

import racingcar.domain.car.Car;

public interface MoveStrategy {
    void move(Car car);
}