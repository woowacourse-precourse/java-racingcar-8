package racingcar.controller;

import java.util.List;
import racingcar.model.RacingGame;
import racingcar.util.InputValidator;
import racingcar.util.StringParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void execute() {
        List<String> nameCollections = getValidCarNames();
        int tryCount = getValidTryCount();

        RacingGame racingGame = new RacingGame(nameCollections);
        for (int i = 0; i < tryCount; i++) {
            racingGame.runOneTurn();
            outputView.printRaceStatus(racingGame.getCarList());
        }
        List<String> finalWinnerName = racingGame.finalWinnerNameReturn();
        outputView.printFinalWinners(finalWinnerName);
    }

    private List<String> getValidCarNames() {
        List<String> carNames = StringParser.parseCarNames(inputView.inputCarName());
        InputValidator.validateCarNames(carNames);
        return carNames;
    }

    private int getValidTryCount() {
        return InputValidator.convertToInt(inputView.inputTryCount());
    }
}
