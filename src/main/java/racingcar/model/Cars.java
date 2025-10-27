package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public void moveAllCars() {
        cars.stream()
                .filter(Car::isMove)
                .forEach(Car::moveForward);
    }

    public void printAllLocation() {
        cars.forEach(Car::printCurrentLocation);
    }
}
