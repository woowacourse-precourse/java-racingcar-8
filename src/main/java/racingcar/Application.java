package racingcar;

import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        String[] names = InputView.readCarNames();
        int count = InputView.readRoundCount();

        RacingGame racingGame = new RacingGame(names);
        racingGame.race(count);
        OutputView.printWinners(racingGame.getWinners());
    }

}
