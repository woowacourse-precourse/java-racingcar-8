package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.view.InputView;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RacingController {
    InputView inputView = new InputView();

    public void start(){
        String[] carNames = inputView.readCarNames();
        int attemptCount = inputView.readAttemptCount();

        List<Car> carList = Arrays.stream(carNames)
                .map(Car::new)
                .collect(Collectors.toList());

        Cars cars = new Cars(carList);
    }
}
