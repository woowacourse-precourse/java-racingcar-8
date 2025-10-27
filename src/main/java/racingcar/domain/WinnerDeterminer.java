package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class WinnerDeterminer {

    private final List<Car> winners;

    public WinnerDeterminer(List<Car> cars) {
        int maxDistance = calculateMaxDistance(cars);
        this.winners = cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();
    }

    private int calculateMaxDistance(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);
    }

    public List<Car> getWinnerCars() {
        return winners;
    }

    public String getWinnersNames() {
        return winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
    }
}
