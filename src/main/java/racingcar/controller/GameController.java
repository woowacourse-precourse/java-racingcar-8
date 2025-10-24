package racingcar.controller;

import racingcar.support.MoveCountParser;
import racingcar.support.NameParser;
import racingcar.view.InputView;

import java.util.List;

public class GameController {
    private InputView inputView;
    private NameParser nameParser;
    private MoveCountParser moveCountParser;

    public GameController() {
        inputView = new InputView();
        nameParser = new NameParser();
        moveCountParser = new MoveCountParser();
    }

    public void run() {
        String carNames = inputView.readCarNames();
        List<String> names = nameParser.parse(carNames);

        String rawMoveCount = inputView.readMoveCount();
        int moveCount = moveCountParser.parse(rawMoveCount);
    }
}