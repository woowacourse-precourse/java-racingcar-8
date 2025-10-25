package racingcar.domain;

import java.util.List;

public class RoundSnapshot {
    private final List<Car> cars;

    public RoundSnapshot(List<Car> cars) {
        this.cars = cars;
    }

    public List<Car> getCars() {
        return cars;
    }

}
