package racingcar.model;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Winner {
    private final List<Car> cars;

    public Winner(List<Car> cars) {
        validate(cars);
        this.cars = cars;
    }

    public List<String> decide() {
        int maxDistance = cars.stream()
                .mapToInt(car -> car.getDistance())
                .max()
                .orElse(0);
        List<Car> winners = cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();
        return winners.stream()
                .map(Car::getName)
                .toList();
    }

    private void validate(List<Car> cars) {
        if (cars.size() <= 1) {
            throw new IllegalArgumentException("자동차는 2대 이상");
        }
    }
}
