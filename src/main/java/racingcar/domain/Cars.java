package racingcar.domain;

import java.util.List;
import racingcar.strategy.RandomMoveStrategy;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Car> getCars() {
        return cars;
    }

    public void moveAll(RandomMoveStrategy randomMoveStrategy) {
        cars.forEach(car -> car.moveOrStop(randomMoveStrategy.generateRandomNumber()));
    }

    public RaceWinners getRaceWinners() {
        List<Car> winners = cars.stream()
                .filter(car -> car.isWinner(getMaxPosition()))
                .toList();
        return new RaceWinners(winners);
    }

    private int getMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }
}
