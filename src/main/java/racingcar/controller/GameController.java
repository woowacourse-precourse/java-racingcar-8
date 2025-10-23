package racingcar.controller;

import static racingcar.view.InputView.readGameCount;

import java.util.ArrayList;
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
        printGameWinner(pickGameWinner(cars));
    }

    private List<Car> pickGameWinner(List<Car> cars) {
        int maxPosition = Integer.MIN_VALUE;
        List<Car> winners = new ArrayList<>();

        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                winners.clear();
                winners.add(car);
                maxPosition = car.getPosition();
            } else if (car.getPosition() == maxPosition) {
                winners.add(car);
            }
        }

        return winners;
    }

    private void printGameResult(List<Car> cars) {
        OutputView.printGameResult(cars);
    }

    private void printGameWinner(List<Car> cars) {
        OutputView.printGameWinner(cars);
    }
}
