package racingcar.controller;

import racingcar.model.Race;
import racingcar.util.NumberGenerator;
import racingcar.util.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private Race race;
    private int tryCount;

    public RacingGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void start() {
        initializeGame();
        outputView.printHeader();
        playGame();
        displayResults();
    }

    private void initializeGame() {
        List<String> carNames = inputView.getCarNames();
        this.tryCount = inputView.getTryCount();

        NumberGenerator generator = new RandomNumberGenerator();
        this.race = new Race(carNames, generator);
    }

    private void playGame() {
        for (int i = 0; i < tryCount; i++) {
            raceOnce();
        }
    }

    private void raceOnce() {
        race.raceOnce();
        outputView.printRaceStatus(race.getCars());
    }

    private void displayResults() {
        List<String> winners = race.getWinners();
        outputView.printFinalWinners(winners);
    }
}
