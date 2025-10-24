package racingcar.controller;

import java.util.List;
import racingcar.dto.CarNames;
import racingcar.dto.Cars;
import racingcar.dto.Winners;
import racingcar.model.Car;
import racingcar.service.MoveStrategy;
import racingcar.service.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final MoveStrategy moveStrategy;

    public RacingGameController(InputView inputView, OutputView outputView,
                                MoveStrategy moveStrategy) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.moveStrategy = moveStrategy;
    }

    public void run() {
        try {
            Cars cars = createCars();
            int attempt = readAttempt();

            RacingGame racingGame = new RacingGame(moveStrategy);
            executeGame(racingGame, cars, attempt);

            printWinners(cars);
        } catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
            throw e;
        }
    }

    private Cars createCars() {
        CarNames carNames = inputView.readCarNames();
        return convertToCars(carNames);
    }

    private Cars convertToCars(CarNames carNames) {
        List<Car> cars = carNames.getCarNames().stream()
                                 .map(Car::new)
                                 .toList();
        return new Cars(cars);
    }

    private int readAttempt() {
        return inputView.readNumberOfAttempt();
    }

    private void executeGame(RacingGame racingGame, Cars cars, int attempt) {
        outputView.printResultHeader();
        for (int i = 0; i < attempt; i++) {
            executeRound(racingGame, cars);
        }
    }

    private void executeRound(RacingGame racingGame, Cars cars) {
        racingGame.executeRound(cars);
        outputView.printRoundResult(cars);
    }

    private void printWinners(Cars cars) {
        Winners winners = cars.findWinners();
        outputView.printResult(winners);
    }

}
