package racingcar.controller;

import racingcar.view.InputView;

public class RacingCarController {
    public void run() {
        InputView inputView = new InputView();
        String CarNames = inputView.inputCarName();
        String tryCount = inputView.inputTryCount();
    }
}
