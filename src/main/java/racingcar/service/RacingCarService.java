package racingcar.service;

import java.util.List;
import racingcar.model.Car;

public interface RacingCarService {

    List<Car> parseCarNames(String carName);

    List<List<Car>> race(int number, List<Car> cars);

    List<Car> findWinners(List<Car> cars);

    void validateAttemptCount(int attemptCount);
}
