package racingcar.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import racingcar.model.Car;
import racingcar.view.ConsoleOutput;

public class CarService {

    private final ConsoleOutput consoleOutput;

    public CarService(ConsoleOutput consoleOutput) {
        this.consoleOutput = consoleOutput;
    }

    public List<Car> makeCarList(String carNames) {
        return toCarList(split(carNames));
    }

    public void startRace(List<Car> cars, int num) {
        for (int i = 0; i < num; i++) {
            cars.forEach(Car::move);
        }
        consoleOutput.printAllCarMovedDist(cars);
    }

    private String[] split(String str) {
        return str.split(",");
    }

    private List<Car> toCarList(String[] names) {
        List<Car> cars = new ArrayList<>();
        Arrays.stream(names)
                .forEach(name -> cars.add(new Car(name, 0)));
        return cars;
    }
}
