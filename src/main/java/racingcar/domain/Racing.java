package racingcar.domain;

import java.util.List;

public class Racing {
    private final List<Car> cars;

    public Racing(List<String> names) {
        this.cars = names.stream().map(Car::new).toList();
    }
}
