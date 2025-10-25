package racingcar.domain;

import java.util.List;

public class RoundSnapshot {
    private final List<CarSnapshot> cars;

    public RoundSnapshot(List<Car> cars) {
        this.cars = cars.stream()
                .map(car -> new CarSnapshot(car.getName(), car.getPosition()))
                .toList();
    }

    public List<CarSnapshot> getCars() {
        return cars;
    }

}
