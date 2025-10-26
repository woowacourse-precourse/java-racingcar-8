package racingcar.model;

import java.util.List;

public class Register {

    private final List<String> carNames;

    public Register(List<String> carNames) {
        this.carNames = carNames;
    }

    public List<Car> createCars() {
        return carNames.stream()
                .map(Car::new)
                .toList();
    }
}
