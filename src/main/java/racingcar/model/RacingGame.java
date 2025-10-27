package racingcar.model;

import racingcar.util.RandomMoveStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RacingGame {
    private final List<Car> cars = new ArrayList<>();

    public void initialize(List<String> names) {
        for (String name : names) {
            cars.add(new Car(new CarName(name)));
        }
    }

    public void playOneRound() {
        for (Car car : cars) {
            boolean canMove = RandomMoveStrategy.isMove();
            if (canMove) {
                car.move();
            }
        }
    }

    public List<String> findWinners() {
        int max = maxPosition();
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    private int maxPosition() {
        int max = 0;
        for (Car car : cars) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

}
