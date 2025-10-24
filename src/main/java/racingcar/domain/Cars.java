package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void moveAll() {
        for (Car car : cars) {
            car.move();
        }
    }

    public List<String> getGameStatus() {
        return cars.stream()
                .map(car -> car.getName() + " : " + "-".repeat(car.getPosition()))
                .toList();
    }

    public List<Car> getGameWinner() {
        int maxPosition = Integer.MIN_VALUE;
        List<Car> winners = new ArrayList<>();

        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                winners.clear();
                winners.add(car);
                maxPosition = car.getPosition();
            } else if (car.getPosition() == maxPosition) {
                winners.add(car);
            }
        }

        return winners;
    }

    public List<String> getWinnerNames() {
        return getGameWinner().stream()
                .map(Car::getName)
                .toList();
    }
}
