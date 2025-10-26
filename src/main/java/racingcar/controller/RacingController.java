package racingcar.controller;

import java.util.List;
import racingcar.view.InputView;

public class RacingController {
    public void run() {
        List<String> names = InputView.readCarName();
        int rounds = InputView.readRound();
    }
}