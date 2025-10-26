package racingcar.controller;

import racingcar.domain.RandomNumberGenerator;
import racingcar.util.InputParser;
import racingcar.domain.CarRacingManager;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class CarRacingController {

    private final RandomNumberGenerator generator;
    private CarRacingManager carRacingManager;

    public CarRacingController(RandomNumberGenerator generator) {
        this.generator = generator;
    }

    public void run() {
        makeCarReady();
        playRace();
        findWinner();
    }

    private void makeCarReady() {
        List<String> carNames = InputParser.parseSplitNames(InputView.inputCarNames());
        carRacingManager = new CarRacingManager(carNames);
    }

    private void playRace() {
        int rounds = InputParser.parseToPositiveInt(InputView.inputTryingCount());
        OutputView.printResultMessage();
        for (int i = 0; i < rounds; i++) {
            carRacingManager.playRound(generator);
            OutputView.printOneRoundStatus(carRacingManager.getCars());
        }
    }

    private void findWinner() {
        OutputView.printWinner(carRacingManager.getWinners());
    }
}
