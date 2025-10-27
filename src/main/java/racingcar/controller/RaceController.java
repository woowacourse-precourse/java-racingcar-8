package racingcar.controller;

import racingcar.model.Cars;
import racingcar.model.Race;
import racingcar.view.OutputView;

public class RaceController {

    private final Race race;
    private final Cars cars;

    public RaceController(String[] carNames, int raceCount) {
        this.race = new Race(carNames, raceCount);
        this.cars = new Cars(carNames);
    }

    public void startRace() {
        OutputView.printRaceStartMessage();

        for (int i = 0; i < race.getRaceCount(); i++) {
            cars.move();
            OutputView.printRaceScore(cars.getCarNames(), cars.getCarScores());
        }
    }

    public void showRaceWinners() {
        OutputView.printRaceWinner(cars.getWinners());
    }
}
