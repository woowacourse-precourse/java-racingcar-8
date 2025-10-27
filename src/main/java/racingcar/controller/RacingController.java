package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.Round;
import racingcar.ui.InputView;
import racingcar.ui.OutputView;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        Cars cars = Cars.from(inputView.readCarNames());
        Round round = Round.from(inputView.readTotalRound());

        playRounds(cars, round);
        printWinners(cars);
    }

    private void playRounds(Cars cars, Round round) {
        outputView.printRoundHeader();

        for (int i = 0; i < round.getTotalRound(); i++) {
            playRound(cars);
        }
    }

    private void playRound(Cars cars) {
        cars.tryMoveAll();
        outputView.printRoundResult(cars.getCarStatuses());
    }

    private void printWinners(Cars cars) {
        outputView.printWinners(cars.findWinners());
    }
}
