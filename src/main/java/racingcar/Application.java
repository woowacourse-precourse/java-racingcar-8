package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        List<String> carNames = inputView.readCarNames();
        int racingCount = inputView.readRacingCount();

        List<Car> cars = createCars(carNames);
        OutputView outputView = new OutputView();
        runRacing(cars, racingCount, outputView);
        printWinners(cars, outputView);
    }

    private static List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        MoveStrategy moveStrategy = new RandomMoveStrategy();
        for (String carName : carNames) {
            cars.add(new Car(carName, moveStrategy));
        }
        return cars;
    }

    private static void runRacing(List<Car> cars, int racingCount, OutputView outputView) {
        outputView.printRacingStart();
        for (int round = 0; round < racingCount; round++) {
            moveAllCars(cars);
            outputView.printRoundResult(cars);
        }
    }

    private static void moveAllCars(List<Car> cars) {
        for (Car car : cars) {
            car.tryMove();
        }
    }

    private static void printWinners(List<Car> cars, OutputView outputView) {
        RacingResult racingResult = new RacingResult();
        List<String> winners = racingResult.findWinners(cars);
        outputView.printWinners(winners);
    }
}
