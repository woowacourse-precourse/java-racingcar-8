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

    public void addCar(Car car){
        cars.add(car);
    }

    public void printAllLocation() {
        cars.forEach(Car::printCurrentLocation);
        System.out.println();
    }

    public List<String> getWinners() {
        int winnerLocation = cars.stream()
                .mapToInt(Car::getCurrentLocation)
                .max()
                .orElse(0);

        List<String> winners = cars.stream()
                .filter(car -> car.getCurrentLocation() == winnerLocation)
                .map(Car::getName)
                .toList();

        return winners;
    }
}
