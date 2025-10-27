package racingcar.domain;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void moveCars(int moveNumber) {
        for (int i = 0; i < moveNumber; i++) {
            cars.forEach(Car::move);
        }
    }

    public List<String> findWinnerNames() {
        int maxMoveDistance = Collections.max(
                cars.stream()
                        .map(Car::getMoveDistance)
                        .toList()
        );
        return cars.stream()
                .filter(car -> car.getMoveDistance() == maxMoveDistance)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Car> getCars() {
        return cars;
    }
}