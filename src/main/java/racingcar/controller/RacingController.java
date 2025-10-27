package racingcar.controller;

import racingcar.view.InputView;

public class RacingController {
    InputView inputView = new InputView();

    public void run() {
        String carNames = inputView.readCarName();
    }
}
