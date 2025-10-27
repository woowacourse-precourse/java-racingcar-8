package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.domain.Car;
import racingcar.util.*;
import racingcar.view.InputView;

import java.util.List;

public class RacingGame {
    private final RacingGameController gameController = new RacingGameController();

    public void start() {
        String carNames = InputView.getCarNames();
        String attempts = InputView.getAttempts();

        List<String> carNameList = CarNamesExtractor.extractCarNames(carNames);
        int attemptsInt = AttemptsConverter.toInt(attempts);

        validateCarNames(carNameList);
        validateAttempts(attemptsInt);
        validateNumberOfCars(carNameList.size());

        List<Car> cars = setCars(carNameList);
        gameController.playGame(cars, attemptsInt);
    }

    private void validateCarNames(List<String> carNameList) {
        carNameList.forEach(CarNameValidator::validate);
    }

    private void validateAttempts(int attempts) {
        AttemptsValidator.validate(attempts);
    }

    private void validateNumberOfCars(int size) {
        NumberOfCarValidator.validate(size);
    }

    private List<Car> setCars(List<String> carNameList) {
        return carNameList.stream()
                .map(Car::new)
                .toList();
    }
}
