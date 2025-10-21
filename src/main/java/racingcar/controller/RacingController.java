package racingcar.controller;

import racingcar.view.InputView;
import java.util.List;

public class RacingController {
    public void run() {
        try {
            List<String> carNames = InputView.inputCarNames();
            System.out.println("입력된 자동차 목록: " + carNames);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
