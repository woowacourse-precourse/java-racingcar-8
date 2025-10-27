package racingcar.domain;

import racingcar.util.RandomNumberGenerator;

import java.util.Collections;
import java.util.List;

public class Cars {
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    public void moveAll() {
        for (Car car : cars) {
            int random = RandomNumberGenerator.generateInRange(RANDOM_MIN, RANDOM_MAX);
            car.move(random);
        }
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
