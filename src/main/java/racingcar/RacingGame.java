package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final MovingStrategy movingStrategy;

    public RacingGame(List<String> carNames) {
        this.cars = createCars(carNames);
        this.movingStrategy = new MovingStrategy();
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> newCars = new ArrayList<>();
        for (String name : carNames) {
            newCars.add(new Car(name));
        }
        return newCars;
    }

    public void playRound() {
        for (Car car : cars) {
            moveCar(car);
        }
    }

    private void moveCar(Car car) {
        if (movingStrategy.shouldMove()) {
            car.move();
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<String> findWinners() {
        int maxPosition = findMaxPosition();
        return collectWinners(maxPosition);
    }

    private int findMaxPosition() {
        int max = 0;
        for (Car car : cars) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    private List<String> collectWinners(int maxPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
