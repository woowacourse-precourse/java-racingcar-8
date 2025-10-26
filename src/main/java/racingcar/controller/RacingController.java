package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;
import java.util.stream.Collectors;

public class RacingController {

    public void run() {
        List<String> carNames = InputView.readCarNames();
        List<Car> carList = carNames.stream().map(Car::new).collect(Collectors.toList());
        Cars cars = new Cars(carList);

        int attempts = InputView.readAttemptCount();

        RacingGame game = new RacingGame(cars, attempts);

        for (int i = 0; i < attempts; i++) {
            game.playRound();
            OutputView.printRoundResults(cars.getCars());
        }

        OutputView.printWinners(cars.getWinners());
    }
}
