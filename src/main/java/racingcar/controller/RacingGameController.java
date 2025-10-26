package racingcar.controller;

import racingcar.domain.RacingGame;
import racingcar.strategy.MoveStrategy;
import racingcar.strategy.RandomMoveStrategy;
import racingcar.view.InputView;
import java.util.List;

// 자동차 경주 게임의 전체 흐름을 제어하는 컨트롤러
public class RacingGameController {
    // 게임을 실행하고 전체 프로세스를 조율
    public void run() {
        List<String> carNames = InputView.readCarNames();
        int racingCount = InputView.readRacingCount();

        MoveStrategy moveStrategy = new RandomMoveStrategy();
        RacingGame game = new RacingGame(carNames, racingCount, moveStrategy);
        game.start();
    }
}

