package racingcar.controller;

import java.util.List;
import racingcar.model.CarInfo;
import racingcar.model.Cars;
import racingcar.model.strategy.MoveStrategy;
import racingcar.model.strategy.RandomMoveStrategy;
import racingcar.util.InputParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {
    private final InputView inputView;
    private final InputParser inputParser;
    private final OutputView outputView;

    public RacingGameController(InputView inputView, InputParser inputParser, OutputView outputView) {
        this.inputView = inputView;
        this.inputParser = inputParser;
        this.outputView = outputView;
    }

    public void run() {
        String carNamesInput = inputView.getCarNames();
        int attempts = inputView.getAttempts();

        String[] carNames = inputParser.parseCarNames(carNamesInput);

        Cars cars = Cars.fromCarNames(carNames);
        MoveStrategy moveStrategy = new RandomMoveStrategy();

        outputView.printResultHeader();
        for (int i = 0; i < attempts; i++) {
            cars.moveCars(moveStrategy);
            outputView.printCurrentLocation(cars.getCarInfos());
        }

        List<CarInfo> winners = cars.getWinners();
        outputView.printWinners(winners);
    }
}
