package racingcar;

import racingcar.strategy.MovementStrategy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> carNames, MovementStrategy movementStrategy) {
        validateInputs(carNames, movementStrategy);
        this.cars = carNames.stream()
                           .map(name -> new Car(name, movementStrategy))
                           .collect(Collectors.toList());
    }

    public void moveAll() {
        for (Car car : cars) {
            car.move();
        }
    }

    public int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public List<String> findWinners() {
        int maxPosition = findMaxPosition();
        return cars.stream()
                .filter(car -> car.isAtPosition(maxPosition))
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    private void validateInputs(List<String> carNames, MovementStrategy movementStrategy) {
        if (carNames == null) {
            throw new IllegalArgumentException("Car names cannot be null");
        }
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("Car names cannot be empty");
        }
        if (movementStrategy == null) {
            throw new IllegalArgumentException("Movement strategy cannot be null");
        }
    }
}