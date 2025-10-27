package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.validator.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.List;

public class RacingController {

    public void run() {
        try {
            List<String> carNames = readAndValidateCarNames();
            int roundCount = readAndValidateRoundCount();

            RacingGame game = new RacingGame(carNames);
            playGame(game, roundCount);
            printWinners(game);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private List<String> readAndValidateCarNames() {
        List<String> carNames = InputView.readCarNames();
        InputValidator.validateCarNames(carNames);
        return carNames;
    }

    private int readAndValidateRoundCount() {
        String roundCountStr = InputView.readRoundCount();
        return InputValidator.validateRoundCount(roundCountStr);
    }

    private void playGame(RacingGame game, int roundCount) {
        OutputView.printExecutionResult();
        for (int i = 0; i < roundCount; i++) {
            List<Car> cars = game.playRound();
            OutputView.printRoundResult(cars);
        }
    }

    private void printWinners(RacingGame game) {
        List<String> winners = game.findWinners();
        OutputView.printWinners(winners);
    }
}