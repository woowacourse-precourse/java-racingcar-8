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
        int attemptCountInput = racingCarView.readInputAttemptCount();
        int attemptCount = validateAttemptCount(attemptCountInput);

        racingCarView.printRacingStart();
        for (int i = 0; i < attemptCount; i++) {
            List<RacingCar> result = racingGame.start();
            racingCarView.printRacingGame(result);
        }

        List<String> winners = racingGame.getWinners();
        racingCarView.printRacingResult(winners);
    }

    private int validateAttemptCount(int input) {
        if (input < 0) {
            throw new IllegalArgumentException("시도 횟수는 0 이상이어야 합니다.");
        }
        return input;
    }
}
