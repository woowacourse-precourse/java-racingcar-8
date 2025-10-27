package racingcar.controller;

import racingcar.view.InputView;

public class RacingCarController {
    private final InputView inputView;

    public RacingCarController() {
        this.inputView = new InputView();
    }

    public void run() {
        // 자동차 이름 입력 받기
        String carNamesInput = inputView.readCarNames();
        // 시도할 횟수 입력 받기
        String attemptCountInput = inputView.readAttemptCount();
    }
}