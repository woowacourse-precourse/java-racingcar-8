package racingcar.service;

import java.util.List;
import racingcar.domain.RacingGame;

public class RacingService {

    public RacingGame createRacingGame(List<String> carNames, int attempts) {
        return new RacingGame(carNames, attempts);
    }

    public void playRacingGame(RacingGame racingGame) {
        racingGame.playGame();
    }

    public void printResult(RacingGame racingGame) {
        racingGame.printResult();
    }
}
