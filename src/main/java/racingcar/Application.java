package racingcar;

import racingcar.service.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            List<String> carNames = InputView.inputCarNames();
            int tryCount = InputView.inputTryCount();

            RacingGame game = new RacingGame(carNames);
            OutputView.printResultMessage();
            game.play(tryCount);
            OutputView.printWinners(game.findWinners());
        } catch (IllegalArgumentException e) {
        }
    }
}

