package racingcar.domain.race.judge;

import racingcar.domain.car.Car;

import java.util.List;

public interface WinnerJudge {
    List<Car> findWinners(List<Car> cars);
}

