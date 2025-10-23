package racingcar.service;

import java.util.List;
import racingcar.model.Car;

public interface RacingCarService {

    List<Car> parseCarNames(String carName);
}
