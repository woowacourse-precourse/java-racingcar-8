package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class WinnerCalculator {

    public static List<String> findWinners(List<Car> cars) {
        int max = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
