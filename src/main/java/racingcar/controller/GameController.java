package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {
    private final InputView inputView;
    private final OutputView outputView;

    public GameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        gameReady();

    }

    private void gameReady() {
        String userInput = readCarName();
        Cars cars = Cars.from(userInput);
        String userInput2 = readRounds();
    }

    private String readRounds() {
        outputView.requestRounds();
        String userInput = inputView.readLine().strip();
        InputValidator.validateRoundsInput(userInput);
        return userInput;
    }

    private String readCarName() {
        outputView.requestCarNames();
        String userInput = inputView.readLine().strip();
        InputValidator.validateCarNamesInput(userInput);
        return userInput;
    }

}
