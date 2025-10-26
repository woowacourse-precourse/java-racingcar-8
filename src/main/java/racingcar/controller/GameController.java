package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.CarName;
import racingcar.domain.Cars;
import racingcar.domain.GameCount;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {
    private Cars cars;

    public GameController() {
        initializeCars();
    }

    public void run() {
        int totalGameCount = getGameCount().getValue();

        OutputView.printGameResultMessage();
        for (int gameCount = 0; gameCount < totalGameCount; gameCount++) {
            cars.moveAll();
            OutputView.printGameResult(cars);
        }

        OutputView.printGameWinner(cars);
    }


    public void initializeCars() {
        List<Car> carList = getCarNames().stream()
                .map(Car::new)
                .toList();

        this.cars = new Cars(carList);
    }

    private GameCount getGameCount() {
        String gameCountValue = InputView.readGameCount();
        return GameCount.from(gameCountValue);
    }

    private List<CarName> getCarNames() {
        String carNamesValue = InputView.readCarNames();
        return CarName.createListFromInput(carNamesValue);
    }
}

