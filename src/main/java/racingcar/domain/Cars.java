package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Collections;
import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void playOneRound() {
        for (Car car : cars) {
            car.addMove(getRandomValue());
        }
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    private int getRandomValue() {
        return Randoms.pickNumberInRange(1, 9);
    }

    public List<String> findWinners() {
        int maxMove = cars.stream()
                .mapToInt(Car::getMove)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getMove() == maxMove)
                .map(Car::getName)
                .toList();
    }
}
