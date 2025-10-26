package racingcar.controller;
import racingcar.repository.RacingInfo;
import racingcar.service.RaceStarting;

import static racingcar.controller.InputVariable.inputCarsName;
import static racingcar.controller.InputVariable.inputTimes;

public class RacingGame {
    private final RacingInfo racingInfo;
    private final RaceStarting raceStarting;
    public RacingGame(RaceStarting raceStarting, RacingInfo racingInfo) {
        this.raceStarting = raceStarting;
        this.racingInfo = racingInfo;
    }

    public void run(){
        try {
            inputCarsName();
            inputTimes();
            raceStarting.race();
            //우승자 출력
        } catch (IllegalArgumentException e) {
            System.err.println("[오류 발생] " + e.getMessage());
        }

    }
}
