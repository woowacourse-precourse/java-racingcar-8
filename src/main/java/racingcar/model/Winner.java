package racingcar.model;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Winner {
    private final List<Car> cars;

    public Winner(List<Car> cars) {
        this.cars = cars;
    }

    public List<String> decide() {
        int maxDistance = cars.stream()
                .mapToInt(car -> car.getDistance().length())
                .max()
                .orElse(0);
        List<Car> winners = cars.stream()
                .filter(car -> car.getDistance().length() == maxDistance)
                .toList();
        return winners.stream()
                .map(Car::getName)
                .toList();
    }
}
