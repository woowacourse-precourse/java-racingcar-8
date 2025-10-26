package racingcar.controller;

import racingcar.domain.RacingGame;
import racingcar.strategy.MoveStrategy;
import racingcar.strategy.RandomMoveStrategy;
import racingcar.view.InputView;
import java.util.List;

public class RacingGameController {
    public void run() {
        List<String> carNames = InputView.readCarNames();
        int racingCount = InputView.readRacingCount();

        MoveStrategy moveStrategy = new RandomMoveStrategy();
        RacingGame game = new RacingGame(carNames, racingCount, moveStrategy);
        game.start();
    }
}

