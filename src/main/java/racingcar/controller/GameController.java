package racingcar.controller;

import static racingcar.view.InputView.readGameCount;

import java.util.List;
import racingcar.domain.Car;
import racingcar.view.OutputView;

public class GameController {
    private final List<Car> cars;

    public GameController(List<Car> cars) {
        this.cars = cars;
    }

    public void run() {
        int totalGameCount = readGameCount();

        System.out.println("실행 결과");
        for (int gameCount = 0; gameCount < totalGameCount; gameCount++) {
            for (Car car : cars) {
                car.move();
            }

            printGameResult(cars);
        }

        // TODO 게임 결과 출력
    }

    private void printGameResult(List<Car> cars) {
        OutputView.printGameResult(cars);

    }
}
