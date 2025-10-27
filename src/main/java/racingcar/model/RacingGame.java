package racingcar.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RacingGame {
    private final Car[] cars;
    private final int roundCount;

    public RacingGame(Car[] cars, int roundCount) {
        this.cars = cars;
        this.roundCount = roundCount;
    }

    public Car[] getCars() {
        return cars;
    }

    public int getRoundCount() {
        return roundCount;
    }

    public void playGame() {
        for (int i = 0; i < roundCount; i++) {
            moveAllCars();
        }
    }

    private void moveAllCars() {
        for (Car car : cars) {
            car.move();
        }
    }

    public List<Car> getWinners() {
        int maxPosition = findMaxPosition();
        return findCarsAtPosition(maxPosition);
    }

    private int findMaxPosition() {
        return Arrays.stream(cars)
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private List<Car> findCarsAtPosition(int position) {
        return Arrays.stream(cars)
                .filter(car -> car.getPosition() == position)
                .toList();
    }
}
