package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.MoveStrategy;
import racingcar.domain.RandomMoveStrategy;

import java.util.ArrayList;
import java.util.List;

public class RacingService {
    private final MoveStrategy strategy = new RandomMoveStrategy();

    public List<Car> createCars(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return cars;
    }

    public void raceRound(List<Car> cars) {
        for (Car car : cars) {
            car.move(strategy);
        }
    }
}
