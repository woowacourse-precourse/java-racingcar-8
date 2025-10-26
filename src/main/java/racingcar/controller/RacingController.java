package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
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
        List<String> names = inputView.getNames();
        Integer numberOfMoves = inputView.getMoveNum();
        Cars cars = Cars.of(names);

        for (int i = 0; i < numberOfMoves; i++) {
            cars.roundProcess();
            outputView.showCurrent(cars);
        }
        List<Car> winners = cars.judgeWinner();
        outputView.showWinners(winners);
    }
}
