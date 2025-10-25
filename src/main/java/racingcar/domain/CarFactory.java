package racingcar.domain;

import java.util.List;

public class CarFactory {

    public CarFactory() {
    }

    public List<Car> createCars(List<String> names) {
        return names.stream()
                .map(Car::new)
                .toList();
    }
}
