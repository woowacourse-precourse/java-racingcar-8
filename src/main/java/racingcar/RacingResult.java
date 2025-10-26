package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class RacingResult {
    public static String winners(List<Car> cars) {
        int max = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<String> names = cars.stream()
                .filter(c -> c.getPosition() == max)
                .map(Car::getCarName)
                .collect(Collectors.toList());

        return String.join(", ", names);
    }
}
