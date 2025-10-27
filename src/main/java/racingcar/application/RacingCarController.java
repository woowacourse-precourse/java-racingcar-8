package racingcar.application;

import java.util.List;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingGame;
import racingcar.io.RacingCarView;

public class RacingCarController {
    private final RacingCarView racingCarView;

    public RacingCarController(RacingCarView racingCarView){
        this.racingCarView = racingCarView;
    }

    public void run() {
        racingCarView.printInputCarNames();
        String carNames = racingCarView.readInputCarNames();
        RacingGame racingGame = new RacingGame(carNames);

        racingCarView.printInputAttemptCount();
        int attemptCount = racingCarView.readInputAttemptCount();

        racingCarView.printRacingStart();
        for (int i = 0; i < attemptCount; i++) {
            List<RacingCar> result = racingGame.start();
            racingCarView.printRacingGame(result);
        }

        List<String> winners = racingGame.getWinners();
        racingCarView.printRacingResult(winners);
    }
}
