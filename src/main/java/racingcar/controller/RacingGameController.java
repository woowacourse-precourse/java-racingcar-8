package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.validator.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.Arrays;
import java.util.List;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final InputValidator inputValidator;

    public RacingGameController(InputView inputView, OutputView outputView, InputValidator inputValidator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputValidator = inputValidator;
    }

    public void run() {
        String[] carNames = readCarNames();
        int roundCount = readRoundCount();

        RacingGame game = createGame(carNames, roundCount);
        playGame(game);
        printWinners(game);
    }

    private String[] readCarNames() {
        outputView.printCarNamesInputMessage();
        String input = inputView.readCarNames();
        String[] names = inputView.splitCarNames(input);
        inputValidator.validateCarNames(names);
        return names;
    }

    private int readRoundCount() {
        outputView.printRoundCountInputMessage();
        String input = inputView.readRoundCount();
        return inputValidator.validateAndParseRoundCount(input);
    }

    private RacingGame createGame(String[] carNames, int roundCount) {
        List<String> nameList = Arrays.asList(carNames);
        Cars cars = new Cars(nameList);
        return new RacingGame(cars, roundCount);
    }

    private void playGame(RacingGame game) {
        outputView.printResultMessage();
        for (int i = 0; i < game.getRoundCount(); i++) {
            game.playRound();
            outputView.printRoundResult(game.getCurrentState());
        }
    }

    private void printWinners(RacingGame game) {
        List<String> winners = game.getWinners();
        outputView.printWinners(winners);
    }
}