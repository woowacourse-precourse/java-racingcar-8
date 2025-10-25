package racingcar.domain;

import java.util.Collections;
import java.util.List;

public class CarRacingManager {

    private final List<Car> cars;

    public CarRacingManager(List<String> carNames) {
        this.cars = carNames.stream()
                .map(Car::new)
                .toList();
    }

    public void playRound(RandomNumberGenerator generator) {
        for (Car car : cars) {
            car.addMove(generator.generate());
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
}
