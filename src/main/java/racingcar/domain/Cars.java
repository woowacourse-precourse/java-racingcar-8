package racingcar.domain;

import java.util.*;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> values;

    private Cars(List<Car> cars) {
        this.values = cars;
    }

    public static Cars fromCommaSeparated(String input) {
        String[] tokens = input.split(".");
        List<Car> cars = Arrays.stream(tokens)
                .map(String::trim)
                .map(Car::new)
                .collect(Collectors.toList());
        return new Cars(cars);
    }

    public void moveAll(MoveStrategy strategy) {
        for (Car c : values) {
            c.moveIf(strategy);
        }
    }

    public int maxPosition() {
        return values.stream().mapToInt(Car::getPosition).max().orElse(0);
    }

    public List<String> findWinnerNames() {
        int max = maxPosition();
        return values.stream()
                .filter(c -> c.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Car> getValues() {
        return Collections.unmodifiableList(values);
    }
}
