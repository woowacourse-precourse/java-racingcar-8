package racingcar.race;

import static racingcar.errorMessage.InputErrorMessage.INVALID_RACING_COUNT_LEAST;
import static racingcar.errorMessage.InputErrorMessage.INVALID_RACING_COUNT_RANGE;

import java.util.List;
import racingcar.car.Cars;
import racingcar.consoleIO.RaceView;

public class Race {
    private static final int LEAST_RACE_COUNT = 1;
    private final Cars cars;
    private int raceCount;

    public Race(String inputRaceCount, Cars cars) {
        validateRaceCount(inputRaceCount);
        this.cars = cars;
    }

    public void racing() {
        RaceView.showRaceProcessing();
        while (raceCount-- > 0) {
            cars.racingOneChapter();
            RaceView.showRacing(cars.toScoreInfos());
        }
    }

    private void validateRaceCount(String raceCountInput) {
        validateInteger(raceCountInput);
        validateLeastCount();
    }

    private void validateInteger(String raceCountInput) {
        try {
            raceCount = Integer.parseInt(raceCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_RACING_COUNT_RANGE);
        }
    }

    private void validateLeastCount() {
        if (raceCount < LEAST_RACE_COUNT) {
            throw new IllegalArgumentException(String.format(INVALID_RACING_COUNT_LEAST, LEAST_RACE_COUNT));
        }
    }

    public void showWinners() {
        List<String> winners = cars.findWinners();
        RaceView.showWinner(winners);
    }

}