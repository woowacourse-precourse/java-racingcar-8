package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final MoveStrategy moveStrategy;

    private RacingGame(List<Car> cars, MoveStrategy moveStrategy) {
        this.cars = cars;
        this.moveStrategy = moveStrategy;
    }

    public static RacingGame of(List<Car> cars, MoveStrategy moveStrategy) {
        return new RacingGame(cars, moveStrategy);
    }

    public void playRound() {
        for (Car car : cars) {
            if (moveStrategy.canMove()) {
                car.move();
            }
        }
    }

    public List<Car> findWinners(List<Car> cars) {
        if (cars.isEmpty()) {
            return new ArrayList<>();
        }

        int maxDistance = findMaxDistance(cars);
        return filterCarsByDistance(cars, maxDistance);
    }

    private int findMaxDistance(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);
    }

    private List<Car> filterCarsByDistance(List<Car> cars, int distance) {
        return cars.stream()
                .filter(car -> car.getDistance() == distance)
                .toList();
    }

    public List<Car> getCars() {
        return cars;
    }
}
