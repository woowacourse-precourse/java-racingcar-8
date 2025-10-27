package racingcar.controller;

import racingcar.model.Car;
import racingcar.view.OutputView;

import java.util.List;
import java.util.stream.Collectors;

public class GameController {
    public void runRace(List<String> carNames, int attemptCount) {
        List<Car> cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());

        OutputView outputView = new OutputView();
        outputView.printRaceResultHeader();

        for (int i = 0; i < attemptCount; i++) {
            for (Car car : cars) {
                car.move();
            }
            outputView.printRoundResult(cars);
        }
    }
}
