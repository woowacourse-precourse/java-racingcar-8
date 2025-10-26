package racingcar.Model;

import java.util.List;

public class Cars {
    private final List<Car> cars;
    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Integer> getAllPositions() {
        return cars.stream()
            .map(Car::getCurrentPosition)
            .toList();
    }

    public List<Car> getWinners() {
        Integer maxPosition = findMaxPosition();

        return cars.stream()
            .filter(car -> car.getCurrentPosition().equals(maxPosition))
            .toList();
    }

    private Integer findMaxPosition() {
        return cars.stream()
            .map(Car::getCurrentPosition)
            .max(Integer::compareTo)
            .orElse(0);
    }
}
