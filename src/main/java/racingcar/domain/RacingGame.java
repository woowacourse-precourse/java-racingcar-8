package racingcar.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.strategy.MoveNumberGenerator;

public class RacingGame {

    public List<Car> createCars(List<String> names, MoveNumberGenerator generator) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name, generator));
        }
        return cars;
    }

    public void runOneRound(List<Car> cars) {
        for (Car car : cars) {
            car.moveIfPossible();
        }
    }

    public List<String> findWinners(List<Car> cars) {
        int maxPos = cars.stream()
                .map(Car::getPosition)
                .max(Comparator.naturalOrder())
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPos)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
