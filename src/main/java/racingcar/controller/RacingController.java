package racingcar.controller;

import racingcar.view.InputView;

public class RacingController {
    InputView inputView = new InputView();

    public void start(){
        String[] carNames = inputView.readCarNames();
        int attemptCount = inputView.readAttemptCount();
    }
}
