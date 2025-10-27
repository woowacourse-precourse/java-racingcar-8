package racingcar.domain;
import java.util.*;
import java.util.stream.Collectors;

public final class WinnerFinder {
    private WinnerFinder(){}

    public static List<String> winnerNames(List<Car> cars) {
        int max = cars.stream().mapToInt(Car::position).max().orElse(0);
        return cars.stream()
                .filter(c -> c.position() == max)
                .map(c -> c.name().value())
                .collect(Collectors.toList());
    }
}
