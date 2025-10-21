package racingcar.controller;

import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import java.util.List;

public class RacingController {

    public void run() {
        try {
            List<String> carNames = InputView.inputCarNames();
            int tryCount = InputView.inputTryCount();

            RacingGame game = new RacingGame(carNames, tryCount);
            game.start();

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
