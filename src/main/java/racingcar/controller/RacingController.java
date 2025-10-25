package racingcar.controller;

import racingcar.view.InputView;

import java.util.List;

public class RacingController {

    private final InputView inputView;

    public RacingController() {
        this.inputView = new InputView();
    }

    public void run() {
        List<String> names = inputView.getNames();
        Integer numberOfMoves = inputView.getMoveNum();
    }
}
