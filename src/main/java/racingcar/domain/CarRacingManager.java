package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Collections;
import java.util.List;

public class CarRacingManager {

    private final List<Car> cars;

    public CarRacingManager(List<String> carNames) {
        this.cars = carNames.stream()
                .map(Car::new)
                .toList();
    }

    public void playRound() {
        for (Car car : cars) {
            car.addMove(getRandomValue());
        }
    }

    public List<String> getWinners() {
        int maxMove = cars.stream()
                .mapToInt(Car::getMove)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getMove() == maxMove)
                .map(Car::getName)
                .toList();
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    private int getRandomValue() {
        return Randoms.pickNumberInRange(1, 9);
    }

}
