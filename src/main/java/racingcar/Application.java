package racingcar;

import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        String[] names = InputView.readCarNames();
        int times = InputView.readTryCount();

        RacingGame game = new RacingGame(names);
        game.play(times);

        String[] winners = game.findWinners();
        OutputView.printWinners(winners);
    }
}
