package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.domain.RoundCount;
import racingcar.input.InputParser;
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
        String carNames = inputView.askCarNamesInput();
        String roundCount = inputView.askRoundCountInput();
        System.out.println();

        outputView.printExecutionResultMessage();

        Cars cars = InputParser.parseToCars(carNames);

        RacingGame racingGame = RacingGame.of(cars, RoundCount.from(roundCount));
        outputView.printRoundResult(racingGame.play());
        outputView.printWinners(racingGame.winnerNames());
    }
}
