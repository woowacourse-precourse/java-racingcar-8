package racingcar;

import racingcar.game.Game;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        var names = InputView.readCarNames();
        int attempts = InputView.readAttempts();

        OutputView.printStart();
        var game = Game.prepare(names);
        var result = game.race(attempts);
        OutputView.printWinners(result.winners());
    }
}
