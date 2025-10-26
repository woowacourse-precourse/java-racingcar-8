package racingcar.model.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.domain.RacingCar;

public class GameService {
    public List<RacingCar> initializeCars(List<String> carNames) {
        List<RacingCar> cars = new ArrayList<>();

        for (String carName : carNames) {
            cars.add(new RacingCar(carName));
        }
        return cars;
    }
}
