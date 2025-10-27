package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_DUPLICATE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.util.RandomUtils;

public class Cars {

    private static final int START = 0;
    private static final int END = 9;

    private final List<Car> cars;

    public static Cars of(List<Car> cars) {
        validateDuplicate(cars);
        return new Cars(cars);
    }

    private Cars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public void moveAll() {
        for (Car car : cars) {
            int randomNumber = RandomUtils.generateRandomNumber(START, END);
            car.move(randomNumber);
        }
    }

    public void printStatus() {
        for (Car car : cars) {
            System.out.println(car);
        }
        System.out.println();
    }

    public List<Car> findWinners() {
        Car winner = Collections.max(cars);
        return cars.stream()
                .filter(car -> car.compareTo(winner) == 0)
                .toList();
    }

    private static void validateDuplicate(List<Car> cars) {
        Set<Car> uniqueCars = new HashSet<>(cars);
        if (uniqueCars.size() != cars.size()) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_DUPLICATE.getMessage());
        }
    }
}
