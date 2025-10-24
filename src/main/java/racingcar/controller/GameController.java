package racingcar.controller;

import racingcar.support.NameParser;
import racingcar.view.InputView;

import java.util.List;

public class GameController {
    private InputView inputView;
    private NameParser nameParser;

    public GameController() {
        inputView = new InputView();
        nameParser = new NameParser();
    }

    public void run() {
        String carNames = inputView.readCarNames();
        List<String> names = nameParser.parse(carNames);
        String moveCount = inputView.readMoveCount();
    }
}