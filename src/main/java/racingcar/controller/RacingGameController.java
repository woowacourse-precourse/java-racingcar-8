package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.service.RacingGame;
import racingcar.util.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {

    private final Validator validator;

    public RacingGameController() {
        this.validator = new Validator();
    }

    public void run() {

        String carsInput = InputView.inputCarName();
        String tryCountInput = InputView.inputTryCount();

        int tryCount = validator.tryCountInput(tryCountInput);

        Cars cars = new Cars(carsInput);
        RacingGame racingGame = new RacingGame(cars);

        OutputView.printExecutionResultHeader();

        for (int i = 0; i < tryCount; i++) {
            racingGame.playRound();
            OutputView.printRoundResult(cars.getCars());
        }

        List<String> winnerNames = cars.getWinnerNames();
        OutputView.printWinners(winnerNames);

    }

}
