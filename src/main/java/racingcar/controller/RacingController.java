package racingcar.controller;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.util.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String carNamesInput = inputView.readCarNames();
        Cars cars = new Cars(carNamesInput);

        String tryCountInput = inputView.readTryCount();
        int tryCount = Validator.validateTryCount(tryCountInput);

        outputView.printRoundResultHeader();
        for (int round = 0; round < tryCount; round++) {
            cars.moveAllCars();
            outputView.printRoundResult(cars.getCarList());
        }

        List<String> winners = cars.findWinners();
        outputView.printWinners(winners);
    }
}
