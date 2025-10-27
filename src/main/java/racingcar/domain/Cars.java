package racingcar.domain;

import java.util.*;
import java.util.stream.Collectors;

public final class Cars {
    private final List<Car> values;

    public Cars(List<Car> cars) {
        this.values = Collections.unmodifiableList(new ArrayList<>(cars));
        validateDuplicateNames();
    }

    public static Cars fromNames(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 1개 이상이어야 합니다.");
        }
        List<Car> cars = names.stream().map(Car::new).collect(Collectors.toList());
        return new Cars(cars);
    }

    private void validateDuplicateNames() {
        Set<String> seen = new HashSet<>();
        for (Car car : values) {
            if (!seen.add(car.name())) {
                throw new IllegalArgumentException("중복된 자동차 이름: " + car.name());
            }
        }
    }

    public List<Car> asList() {
        return values;
    }

    public int maxPosition() {
        return values.stream().mapToInt(Car::position).max().orElse(0);
    }

    public List<String> winnerNames() {
        int max = maxPosition();
        return values.stream()
                .filter(c -> c.position() == max)
                .map(Car::name)
                .sorted()
                .collect(Collectors.toList());
    }
}
