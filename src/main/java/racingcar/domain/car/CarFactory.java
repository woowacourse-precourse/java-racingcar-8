package racingcar.domain.car;

import java.util.List;

import java.util.stream.Collectors;

public class CarFactory {
    public List<Car> fromCarNames(List<String> carNames) {
        return carNames.stream()
                .map(Car::of)
                .collect(Collectors.toList());
    }
}