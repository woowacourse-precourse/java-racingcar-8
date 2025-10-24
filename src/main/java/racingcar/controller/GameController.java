package racingcar.controller;

import static racingcar.view.InputView.readGameCount;

import racingcar.domain.Cars;
import racingcar.view.OutputView;

public class GameController {
    private final Cars cars;

    public GameController(Cars cars) {
        this.cars = cars;
    }

    public void run() {
        int totalGameCount = readGameCount();

        System.out.println("실행 결과");
        for (int gameCount = 0; gameCount < totalGameCount; gameCount++) {
            cars.moveAll();
            OutputView.printGameResult(cars);
        }
        OutputView.printGameWinner(cars);
    }

}
