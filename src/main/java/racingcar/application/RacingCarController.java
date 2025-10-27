package racingcar.application;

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
        // TODO: 자동차 클래스 생성
        racingCarView.printInputAttemptCount();
        int attemptCount = racingCarView.readInputAttemptCount();
        // TODO: 자동차 경주
        racingCarView.printRacingResult();
        racingCarView.printRacingResultByCar("carName", attemptCount);
        racingCarView.printFinalRacingResult("carName");
    }
}
