package racingcar;

import racingcar.game.Game;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        try {
            var names = InputView.readCarNames();
            int attempts = InputView.readAttempts();

            OutputView.printStart();
            var game = Game.prepare(names);
            var result = game.race(attempts);
            OutputView.printWinners(result.winners());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage()); // System.exit() 없이 자연 종료
        }
    }
}
