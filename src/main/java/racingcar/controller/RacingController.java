package racingcar.controller;

import java.util.List;
import racingcar.domain.GameRule;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;

public class RacingController {
    public void run() {
        InputView inputView = new InputView();
        GameRule gameRule = new GameRule();

        try {
            List<String> carNames = inputView.readCarNames();
            RacingGame racingGame = new RacingGame(carNames, gameRule);

            String roundsString = inputView.readRounds();
            int rounds = gameRule.parseAndValidateRounds(roundsString);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }
    }
}
