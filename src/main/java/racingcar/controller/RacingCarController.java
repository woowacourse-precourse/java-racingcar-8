package racingcar.controller;

import racingcar.domain.RacingCar;
import racingcar.util.CarNameParser;
import racingcar.validate.Validator;
import racingcar.view.OutputView;

import java.util.List;

import static racingcar.util.RandomNumGenerator.generateNewRandomNumber;

public class RacingCarController {

    public void start(String inputCarNames, int inputAttemptCount) {
        List<RacingCar> racingCars = generateRacingCars(inputCarNames);

        for(int i = 0; i < inputAttemptCount; i++) {
            for (RacingCar racingCar : racingCars) {
                attemptMove(racingCar);
            }
        }
    }



    private void attemptMove(RacingCar racingCar) {
        int randomNumber = generateNewRandomNumber();
        if (racingCar.isMoveable(randomNumber)) {
            racingCar.move();
        }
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
