package racingcar.domain;

import java.util.*;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> values;

    public Cars(List<Car> cars) {
        this.values = List.copyOf(cars);
    }

    public void raceRound(MoveStrategy strategy) {
        values.forEach(car -> car.moveIf(strategy));
    }

    public List<Car> all() {
        return values;
    }

    public List<String> winners() {
        int max = values.stream().mapToInt(Car::position).max().orElse(0);
        return values.stream()
                .filter(c -> c.position() == max)
                .map(Car::name)
                .collect(Collectors.toList());
    }
}