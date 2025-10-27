package racingcar.model;

import java.util.List;

public class WinnerJudge {

    private final List<Car> cars;

    public WinnerJudge(List<Car> cars) {
        this.cars = cars;
    }

    public List<String> findWinners() {
        int maxDistance = getMaxDistance();
        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .map(Car::getName)
                .toList();
    }

    private int getMaxDistance() {
        return cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);
    }
}
