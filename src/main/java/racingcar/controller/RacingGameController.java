package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String[] carNames = readCarNames();
        int roundCount = readRoundCount();
    }

    private String[] readCarNames() {
        outputView.printCarNamesInputMessage();
        String input = inputView.readCarNames();
        return inputView.splitCarNames(input);
    }

    private int readRoundCount() {
        outputView.printRoundCountInputMessage();
        return inputView.readRoundCount();
    }

}
