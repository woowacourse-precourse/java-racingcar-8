package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class WinnerCalculator {

    public static List<String> calculate(List<Car> cars) {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.isAtPosition(maxPosition))
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
