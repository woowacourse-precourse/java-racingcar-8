package racingcar.controller;

import racingcar.domain.RacingCar;
import racingcar.util.CarNameParser;
import racingcar.validate.Validator;

import java.util.List;

public class RacingCarController {

    public void start(String inputCarNames, String inputAttemptCount) {
        List<RacingCar> racingCars = generateRacingCars(inputCarNames);
    }

    private List<RacingCar> generateRacingCars(String carNameText) {
        List<String> carNameList = CarNameParser.parseCarNames(carNameText);
        return carNameList.stream()
                .map(String::trim)
                .peek(Validator::validateCarName)
                .map(RacingCar::new)
                .toList();
    }
}
