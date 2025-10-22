package racingcar.controller;

import java.util.List;
import racingcar.domain.GameRule;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;

public class RacingController {
    public void run() {
        InputView inputView = new InputView();
        GameRule gameRule = new GameRule();

        List<String> carNames = inputView.readCarNames();

        RacingGame racingGame = new RacingGame(carNames, gameRule);
    }
}
