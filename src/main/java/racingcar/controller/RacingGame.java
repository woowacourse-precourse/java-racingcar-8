package racingcar.controller;
import racingcar.repository.RacingInfo;
import racingcar.service.RaceStarting;
import racingcar.view.RacingResult;

import static racingcar.controller.InputVariable.inputCarsName;
import static racingcar.controller.InputVariable.inputTimes;

public class RacingGame {
    private final RaceStarting raceStarting;
    private final RacingResult racingResult;
    private final RacingInfo racingInfo;

    public RacingGame(RaceStarting raceStarting, RacingResult  racingResult, RacingInfo racingInfo) {
        this.raceStarting = raceStarting;
        this.racingResult = racingResult;
        this.racingInfo = racingInfo;

    }

    public void run(){
        try {
            inputCarsName();
            inputTimes();
            raceStarting.race();
            racingResult.printRacingFinalResult(racingInfo);
        } catch (IllegalArgumentException e) {
            System.err.println("[ERROR] " + e.getMessage());
            throw e;
        }

    }
}
