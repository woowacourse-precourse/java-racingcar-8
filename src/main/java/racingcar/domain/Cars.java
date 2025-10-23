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
}
