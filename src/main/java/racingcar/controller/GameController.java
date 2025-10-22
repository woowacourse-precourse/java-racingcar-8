package racingcar.controller;

import racingcar.view.InputView;

public class GameController {
    private InputView inputView;

    public GameController() {
        inputView = new InputView();
    }

    public void run() {
        String carNames = inputView.readCarNames();
    }
}