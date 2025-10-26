package racingcar.controller;

import racingcar.model.Cars;
import racingcar.model.NumberGenerator;
import racingcar.model.RandomNumber;
import racingcar.model.TryCount;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        List<String> carNames = List.of(inputView.readCarNames().split(","));
        String countInput = inputView.readAttempts();

        Cars cars = new Cars(carNames);
        TryCount trycount = new TryCount(countInput);

        int tryCount = trycount.getCount();

        NumberGenerator randomGenerator = new RandomNumber();

        outputView.printExecutionHeader();

        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(randomGenerator);
            outputView.printExecutionResults(cars.getStatements());
        }

        outputView.printWinnerHeader();
        outputView.printWinner(cars.winner());
    }
}
