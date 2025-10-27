package racingcar.domain;

import java.util.*;

public class Race {
    private final List<Car> cars;

    public Race(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("cars must not be empty");
        }
        this.cars = new ArrayList<>(cars);
    }

    /** 1라운드 진행 */
    public void round(MovePolicy policy) {
        for (Car car : cars) {
            car.moveIf(policy);
        }
    }

    public List<Car> carsView() {
        return Collections.unmodifiableList(cars);
    }
}
