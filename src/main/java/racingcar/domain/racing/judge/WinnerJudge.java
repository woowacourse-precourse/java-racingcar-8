package racingcar.domain.racing.judge;

import racingcar.domain.car.Car;

import java.util.List;

public interface WinnerJudge {
    List<String> findWinners(List<Car> cars);
}

