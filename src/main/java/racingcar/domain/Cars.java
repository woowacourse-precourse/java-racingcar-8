package racingcar.domain;

import java.util.*;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> values;

    private Cars(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록이 비어 있습니다.");
        }
        // 중복 이름 금지
        Set<String> names = new HashSet<>();
        for (Car c : cars) {
            if (!names.add(c.getName())) {
                throw new IllegalArgumentException("자동차 이름이 중복됩니다: " + c.getName());
            }
        }
        this.values = cars;
    }

    public static Cars fromCommaSeparated(String input) {
        if (input == null) {
            throw new IllegalArgumentException("자동차 이름 입력이 null 입니다.");
        }
        String[] tokens = input.split(",");
        List<Car> cars = Arrays.stream(tokens)
                .map(String::trim)
                .map(Car::new)   // Car 내부에서 이름 검증
                .collect(Collectors.toList());
        return new Cars(cars);
    }

    public void moveAll(MoveStrategy strategy) {
        for (Car c : values) {
            c.moveIf(strategy);
        }
    }

    public int maxPosition() {
        return values.stream()
                .mapToInt(Car::getPosition)
                .max().orElse(0);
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