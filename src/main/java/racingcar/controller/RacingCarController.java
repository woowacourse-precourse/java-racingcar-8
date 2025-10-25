package racingcar.controller;

import racingcar.domain.RacingCar;
import racingcar.validate.Validator;

import java.util.List;

public class RacingCarController {

    public void start(List<String> carNames) {
        List<RacingCar> racingCars = setRacingCars(carNames);
    }

    private List<RacingCar> setRacingCars(List<String> carNames) {
        return carNames.stream()
                .peek(Validator::validateCarName)
                .map(RacingCar::new)
                .toList();
    }
}
