package racingcar.service;

import racingcar.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class CarService {
    private List<Car> cars = new ArrayList<>();

    public List<Car> separateCar(String carNames) {
        StringTokenizer carTokenizer = new StringTokenizer(carNames, ",");
        while (carTokenizer.hasMoreTokens()) {
            Car car = new Car(carTokenizer.nextToken(), 0);
            cars.add(car);
        }
        return cars;
    }
}
