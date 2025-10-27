package racingcar;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

public class RacingCars {
    private final List<Car> values;

    public RacingCars(final List<Car> cars) {
        validateNoDuplicateNames(cars);
        this.values = new ArrayList<>(cars);
    }

    public List<Car> asList() {
        return Collections.unmodifiableList(values);
    }

    public void advanceAll(final RandomNumberGenerator rng) {
        for (Car car : values) {
            int random = rng.next0to9();
            car.moveIfCanAdvance(random);
        }
    }

    public List<Car> findWinners() {
        int max = maxPosition();
        return values.stream()
                .filter(c -> c.position() == max)
                .collect(Collectors.toList());
    }

    private int maxPosition() {
        int max = 0;
        for (Car car : values) {
            if (car.position() > max) {
                max = car.position();
            }
        }
        return max;
    }

    private void validateNoDuplicateNames(final List<Car> cars) {
        Set<String> seen = new HashSet<>();
        for (Car c : cars) {
            String name = c.name();
            if (seen.contains(name)) {
                throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다: " + name);
            }
            seen.add(name);
        }
    }
}