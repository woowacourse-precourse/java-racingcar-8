package racingcar.controller;

import racingcar.view.InputView;

import java.util.List;

public class RacingController {
    private final InputView input = new InputView();

    public void run() {
        List<String> names = input.readCarNames();
        int tryCount = input.readTryCount();
    }
}
