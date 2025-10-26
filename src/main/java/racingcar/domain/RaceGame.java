package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.util.RandomNumberGenerator;

public class RaceGame {
    private final List<Car> cars;
    private final RandomNumberGenerator randomNumberGenerator;

    public RaceGame(List<Car> cars, RandomNumberGenerator randomNumberGenerator) {
        this.cars = cars;
        this.randomNumberGenerator = randomNumberGenerator;
    }

    public void moveAll() {
        for (Car car : cars) {
            int randomNumber = randomNumberGenerator.generate();
            car.move(randomNumber);
        }
    }

    public List<String> getWinners() {
        int maxPosition = findMaxPosition();

        return cars.stream().filter(car -> car.getPosition() == maxPosition).map(Car::getName)
                .collect(Collectors.toList());
    }

    private int findMaxPosition() {
        return cars.stream().mapToInt(Car::getPosition).max().orElse(0);
    }
}