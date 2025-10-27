package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.CarName;
import racingcar.util.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        List<String> names = inputView.readCarNames();
        int tryCount = inputView.readTryCount();

        List<Car> cars = createCars(names);

        outputView.printHeader();
        for (int i = 0; i < tryCount; i++) {
            runOneRound(cars);
            outputView.printRound(cars);
        }

        List<String> winners = findWinners(cars);
        outputView.printWinners(winners);
    }

    private List<Car> createCars(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(new CarName(name)));
        }
        return cars;
    }

    private void runOneRound(List<Car> cars) {
        for (Car car : cars) {
            boolean canMove = RandomMoveStrategy.isMove();
            if (canMove) {
                car.move();
            }
        }
    }

    private List<String> findWinners(List<Car> cars) {
        int max = maxPosition(cars);
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    private int maxPosition(List<Car> cars) {
        int max = 0;
        for (Car car : cars) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }
}
