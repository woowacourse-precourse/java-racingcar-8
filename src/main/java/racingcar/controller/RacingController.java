package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.RandomMoveStrategy;
import racingcar.service.RacingGame;

import static racingcar.view.InputView.inputCarNames;
import static racingcar.view.InputView.inputRoundCount;
import static racingcar.view.OutputView.*;

import java.util.List;

public class RacingController {

    public void run() {
        Cars cars = createCars();
        int roundCount = getRoundCount();

        RacingGame game = new RacingGame(cars, roundCount, new RandomMoveStrategy());

        playGame(game);
        announceWinners(game);
    }

    private Cars createCars() {
        String carNames = inputCarNames();
        return new Cars(carNames);
    }

    private int getRoundCount() {
        return inputRoundCount();
    }

    private void playGame(RacingGame game) {
        printResultMessage();
        List<List<Car>> roundResults = game.play();

        for (List<Car> roundResult : roundResults) {
            printRoundResult(roundResult);
        }
    }

    private void announceWinners(RacingGame game) {
        List<Car> winners = game.getWinners();
        printWinners(winners);
    }
}
