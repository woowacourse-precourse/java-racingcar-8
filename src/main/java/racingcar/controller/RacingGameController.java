package racingcar.controller;

import racingcar.model.Cars;
import racingcar.model.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.List;

public class RacingGameController {
    public void start() {
        List<String> names = InputView.readCarNames();
        int attempts = InputView.readAttemptCount();

        Cars cars = new Cars(names);
        RacingGame game = new RacingGame(cars, attempts);

        OutputView.printRoundHeader();
        game.play();

        for (List<racingcar.model.Car> snapshot : game.getRoundSnapshots()) {
            OutputView.printRound(snapshot);
        }

        OutputView.printWinners(game.getWinners());
    }
}
