package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.domain.RoundCount;
import racingcar.input.InputParser;
import racingcar.input.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        Cars cars = readCarsFromUser();
        RoundCount roundCount = readRoundCountFromUser();

        outputView.printExecutionResultMessage();

        RacingGame racingGame = RacingGame.of(cars, roundCount);

        outputView.printRoundResult(racingGame.play());
        outputView.printWinners(racingGame.winnerNames());
    }

    private Cars readCarsFromUser() {
        String rawCarNames = inputView.askCarNamesInput();
        InputValidator.validate(rawCarNames);
        return InputParser.parseToCars(rawCarNames);
    }

    private RoundCount readRoundCountFromUser() {
        String rawRoundCount = inputView.askRoundCountInput();
        InputValidator.validate(rawRoundCount);
        System.out.println();
        return RoundCount.from(rawRoundCount);
    }
}
