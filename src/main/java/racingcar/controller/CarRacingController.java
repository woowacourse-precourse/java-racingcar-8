package racingcar.controller;

import racingcar.domain.RandomNumberGenerator;
import racingcar.util.InputParser;
import racingcar.domain.CarRacingManager;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class CarRacingController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RandomNumberGenerator generator;
    private CarRacingManager carRacingManager;

    public CarRacingController(InputView inputView, OutputView outputView, RandomNumberGenerator generator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.generator = generator;
    }

    public void run() {
        makeCarReady();
        playRace();
        findWinner();
    }

    private void makeCarReady() {
        List<String> carNames = InputParser.parseSplitNames(inputView.inputCarNames());
        carRacingManager = new CarRacingManager(carNames);
    }

    private void playRace() {
        int rounds = InputParser.parseToPositiveInt(inputView.inputTryingCount());
        outputView.printResultMessage();
        for (int i = 0; i < rounds; i++) {
            carRacingManager.playRound(generator);
            outputView.printOneRoundStatus(carRacingManager.getCars());
        }
    }

    private void findWinner() {
        outputView.printWinner(carRacingManager.getWinners());
    }
}
