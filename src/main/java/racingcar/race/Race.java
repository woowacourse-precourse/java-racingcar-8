package racingcar.race;

import racingcar.car.CarScoreInfo;
import racingcar.car.Cars;
import racingcar.consoleIO.RaceView;

import java.util.ArrayList;
import java.util.List;

import static racingcar.errorMessage.InputErrorMessage.*;

public class Race {
    private List<CarScoreInfo> recentScore;
    private int raceCount;
    private static final int LEAST_RACE_COUNT = 1;

    public Race(String inputRaceCount) {
        recentScore=new ArrayList<>();
        validateRaceCount(inputRaceCount);
    }

    public void racing(Cars cars) {
        RaceView.showRaceProcessing();
        while (raceCount --> 0) {
            recentScore = cars.racingOneChapter();
            RaceView.showRacing(recentScore);
        }
    }

    private void validateRaceCount(String raceCountInput) {
        validateInteger(raceCountInput);
        validateLeastCount();
    }

    private void validateInteger(String raceCountInput){
        try {
            raceCount = Integer.parseInt(raceCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_RACING_COUNT_RANGE);
        }
    }

    private void validateLeastCount() {
        if(raceCount<LEAST_RACE_COUNT) {
            throw new IllegalArgumentException(String.format(INVALID_RACING_COUNT_LEAST, LEAST_RACE_COUNT));
        }
    }

}