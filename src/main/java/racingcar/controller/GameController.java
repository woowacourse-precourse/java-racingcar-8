package racingcar.controller;

import racingcar.domain.Car;
import racingcar.factory.CarFactory;
import racingcar.domain.RacingCarGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class GameController {
    public void run() {
        String rawCarNames = InputView.readCarNames();

        List<Car> cars = CarFactory.parseCars(rawCarNames);
        int trialCount = InputView.readTrialCount();

        RacingCarGame racingGame = new RacingCarGame(cars, trialCount);
        racingGame.play();
        racingGame.decideWinner();

        OutputView.displayGameHistory(racingGame.getHistory());
        OutputView.showWinners(racingGame.getWinners());
    }
}
