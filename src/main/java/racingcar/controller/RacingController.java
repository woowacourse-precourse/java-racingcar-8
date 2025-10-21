package racingcar.controller;

import racingcar.view.InputView;
import java.util.List;

public class RacingController {

    public void run() {
        try {
            List<String> carNames = InputView.inputCarNames();
            int tryCount = InputView.inputTryCount();

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
