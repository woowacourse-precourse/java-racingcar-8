package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import racingcar.domain.move.RandomMoveStrategy;

public final class Cars {
    private final List<Car> values;

    private Cars(List<Car> values) {
        this.values = values;
    }

    public static Cars fromCommaSeparated(String line) {
        String trimmed = line == null ? "" : line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException();
        }
        String[] parts = trimmed.split(",");
        List<Car> cars = new ArrayList<>();
        LinkedHashSet<String> seen = new LinkedHashSet<>();
        for (String part : parts) {
            String name = part.trim();
            Car car = Car.of(name);
            if (seen.contains(car.name())) {
                throw new IllegalArgumentException();
            }
            seen.add(car.name());
            cars.add(car);
        }
        return new Cars(cars);
    }

    public void moveAll(RandomMoveStrategy strategy) {
        for (Car car : values) {
            car.moveIf(strategy);
        }
    }

    public int maxPosition() {
        int max = 0;
        for (Car car : values) {
            if (car.position() > max) {
                max = car.position();
            }
        }
        return max;
    }

    public List<String> winnerNames() {
        int max = maxPosition();
        List<String> winners = new ArrayList<>();
        for (Car car : values) {
            if (car.position() == max) {
                winners.add(car.name());
            }
        }
        return winners;
    }

    public List<Car> list() {
        return Collections.unmodifiableList(values);
    }
}
