package racingcar.controller;

import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.List;

public class RacingController {

    public void run() {
        try {
            List<String> carNames = InputView.inputCarNames();
            int tryCount = InputView.inputTryCount();

            RacingGame game = new RacingGame(carNames, tryCount);
            OutputView.printHeader();
            game.start();

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
