package racingcar.controller;

import java.util.List;
import racingcar.model.CarInfo;
import racingcar.model.Cars;
import racingcar.model.strategy.MoveStrategy;
import racingcar.model.strategy.RandomMoveStrategy;
import racingcar.model.InputHandler;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {
    private final InputView inputView;
    private final InputHandler inputHandler;
    private final OutputView outputView;

    public RacingGameController(InputView inputView, InputHandler inputHandler, OutputView outputView) {
        this.inputView = inputView;
        this.inputHandler = inputHandler;
        this.outputView = outputView;
    }

    public void run() {
        String carNamesInput = inputView.getCarNames();
        int attemptsCount = inputView.getAttemptsCount();

        String[] carNames = inputHandler.parseCarNames(carNamesInput);
        inputHandler.validateAttemptsCount(attemptsCount);

        Cars cars = Cars.fromCarNames(carNames);
        MoveStrategy moveStrategy = new RandomMoveStrategy();

        outputView.printResultHeader();
        for (int i = 0; i < attemptsCount; i++) {
            cars.moveCars(moveStrategy);
            outputView.printCurrentLocation(cars.getCarInfos());
        }

        List<CarInfo> winners = cars.getWinners();
        outputView.printWinners(winners);
    }
}
