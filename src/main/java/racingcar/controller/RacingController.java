package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.GameRule;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    public void run() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        GameRule gameRule = new GameRule();

        try {
            List<String> carNames = inputView.readCarNames();
            RacingGame racingGame = new RacingGame(carNames, gameRule);

            String roundsString = inputView.readRounds();
            int rounds = gameRule.parseAndValidateRounds(roundsString);

            outputView.printExecutionResult();

            for (int i = 0; i < rounds; i++) {
                racingGame.runRound();
                outputView.printRoundResult(racingGame.getCars());
            }

            List<Car> winners = racingGame.findWinners();
            outputView.printWinners(winners);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }
    }
}
