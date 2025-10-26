package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.view.InputView;

public class RacingController {
    public void run() {
        List<String> names = InputView.readCarName();
        int rounds = InputView.readRound();

        List<Car> cars = names.stream().map(Car::new).toList();
        RacingGame game = new RacingGame(cars);
    }
}