package racingcar.controller;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.util.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {

    private Cars cars;
    private int tryCount;

    public void run() {
        setupGame();
        runRace();
        printResult();
    }

    private void setupGame() {
        String carNamesInput = InputView.readCarNames();
        String[] validatedNames = InputValidator.validateCarNamesInput(carNamesInput);
        this.cars = new Cars(validatedNames);

        String tryCountInput = InputView.readTryCount();
        this.tryCount = InputValidator.validateTryCount(tryCountInput);
    }

    private void runRace() {
        OutputView.printRoundHeader();
        for (int i = 0; i < tryCount; i++) {
            cars.playRound();
            OutputView.printRoundResult(cars.getCars());
        }
    }

    private void printResult() {
        List<String> winners = cars.findWinners();
        OutputView.printWinners(winners);
    }

}
