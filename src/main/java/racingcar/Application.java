package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        List<String> carNames = inputView.readCarNames();
        int racingCount = inputView.readRacingCount();

        List<Car> cars = createCars(carNames);
        runRacing(cars, racingCount);
    }

    private static List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }
        return cars;
    }

    private static void runRacing(List<Car> cars, int racingCount) {
        for (int round = 0; round < racingCount; round++) {
            moveAllCars(cars);
        }
    }

    private static void moveAllCars(List<Car> cars) {
        for (Car car : cars) {
            car.tryMove();
        }
    }
}
