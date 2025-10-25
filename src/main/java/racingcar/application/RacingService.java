package racingcar.application;

import racingcar.domain.Car;
import racingcar.domain.MoveStrategy;
import racingcar.domain.RacingGame;
import racingcar.domain.Winner;

import java.util.List;

public class RacingService {
    private final MoveStrategy moveStrategy;

    public RacingService(MoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }

    public MoveStrategy getMoveStrategy() {
        return moveStrategy;
    }

    public RacingGame createRacingGame(List<String> carNames, int attemptCount) {
        InputValidator.validateCarNames(carNames);
        return new RacingGame(carNames, attemptCount);
    }

    public void playRacingGame(RacingGame racingGame) {
        for (int i = 0; i < racingGame.getAttemptCount(); i++) {
            racingGame.playRound(moveStrategy);
        }
    }

    public Winner determineWinner(RacingGame racingGame) {
        return racingGame.getWinner();
    }

    public List<String> getCurrentResults(RacingGame racingGame) {
        return racingGame.getCarDisplayStrings();
    }
}
