package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private final Cars cars;

    public Race(Cars cars) {
        this.cars = cars;
    }

    public void tick(MoveStrategy strategy) {
        cars.moveAll(strategy);
    }

    public List<Car> winners() {
        int max = cars.maxPosition();
        List<Car> result = new ArrayList<>();
        for (Car car : cars.getCars()) {
            if (car.getPosition() == max) result.add(car);
        }
        return result;
    }

    public List<Car> currentCars() {
        return cars.getCars();
    }
}
