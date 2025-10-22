package racingcar.domain.car;

import java.util.Collections;
import java.util.List;
import racingcar.domain.move.MoveStrategy;

public class Cars {

    private final List<Car> cars;

    private Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars of(List<Car> cars) {
        return new Cars(cars);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public void moveAll(MoveStrategy moveStrategy) {
        cars.forEach(car -> car.attemptToMove(moveStrategy));
    }

    public List<String> findWinnerNames() {
        int maxPosition = findMaxPosition();
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getDriverName)
                .toList();
    }

    private int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }
}