package racingcar;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.game.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        List<String> names = InputView.readCarNames();
        int attempts = InputView.readAttempts();

        RacingGame game = new RacingGame(Cars.fromNames(names), new RandomMoveStrategy());
        OutputView.printResultHeader();
        game.race(attempts, OutputView::printRound);
        OutputView.printWinners(game.winners());
    }
}