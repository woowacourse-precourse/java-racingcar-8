package racingcar.controller;

import java.util.List;
import java.util.Arrays;
import racingcar.view.Input;

public class RaceController {
    private final Input inputView;
//    private final Output ouputView;

    public RaceController() {
        this.inputView = new Input();
//        this.outputView = new Output();
    }

    public void run() {
        String rawInput = inputView.readCarNames();
        List<String> carNames = Arrays.asList(rawInput.split(delimiters));
    }
}
