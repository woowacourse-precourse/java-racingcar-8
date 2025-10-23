package racingcar.controller;

import static racingcar.view.InputView.readGameCount;

import java.util.List;
import racingcar.domain.Car;

public class GameController {
    private final List<Car> cars;

    public GameController(List<Car> cars) {
        this.cars = cars;
    }

    public void run() {
        int totalGameCount = readGameCount();

        for (int gameCount = 0; gameCount < totalGameCount; gameCount++) {
            for (Car car : cars) {
                car.move();
            }

            // TODO 게임 현황 출력
        }

        // TODO 게임 결과 출력
    }
}
