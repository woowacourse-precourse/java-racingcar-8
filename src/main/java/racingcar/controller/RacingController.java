package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.view.InputView;

import java.util.List;

public class RacingController {
    InputView inputView = new InputView();

    public void start(){
        List<String> carNames = inputView.readCarNames();
        int attemptCount = inputView.readAttemptCount();

        List<Car> carList = carNames.stream()
                .map(Car::new)
                .toList();

        Cars cars = new Cars(carList);
    }
}
