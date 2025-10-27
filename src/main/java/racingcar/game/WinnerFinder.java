package racingcar.game;

import racingcar.domain.Car;
import java.util.List;
import java.util.stream.Collectors;

public class WinnerFinder {

    public List<String> findWinners(List<Car> cars) {
        if (cars.isEmpty()) {
            return List.of();
        }

        int maxPosition = findMaxPosition(cars);
        return findCarsWithMaxPosition(cars, maxPosition);
    }

    private int findMaxPosition(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private List<String> findCarsWithMaxPosition(List<Car> cars, int maxPosition) {
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
