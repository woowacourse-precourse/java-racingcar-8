package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;

public class Cars {
    private static final String ERROR_INPUT_NULL = "자동차 이름 입력이 비어있습니다.";
    private static final String ERROR_INPUT_EMPTY = "자동차 이름을 한 개 이상 입력해야 합니다.";
    private static final String ERROR_DUPLICATE_NAME = "같은 자동차가 입력되었습니다.";

    private final List<Car> values;

    public Cars(List<Car> cars) {
        validateUniqueNames(cars);
        this.values = new ArrayList<>(cars);
    }

    public static Cars fromNames(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return new Cars(cars);
    }

    public static Cars fromCommaSeparated(String input) {
        if (input == null) {
            throw new IllegalArgumentException(ERROR_INPUT_NULL);
        }
        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        if (names.isEmpty()) {
            throw new IllegalArgumentException(ERROR_INPUT_EMPTY);
        }
        return fromNames(names);
    }

    private void validateUniqueNames(List<Car> cars) {
        Set<Car> seen = new HashSet<>();
        for (Car car : cars) {
            if (!seen.add(car)) {
                throw new IllegalArgumentException(ERROR_DUPLICATE_NAME);
            }
        }
    }

    public List<Car> values() {
        return Collections.unmodifiableList(values);
    }

    public void moveOnce(MoveDecider decider) {
        for (Car car : values) {
            if (decider.canMove()) {
                car.move();
            }
        }
    }

    public List<Car> winners() {
        int max = 0;
        for (Car car : values) {
            max = Math.max(max, car.getDistance());
        }
        List<Car> result = new ArrayList<>();
        for (Car car : values) {
            if (car.getDistance() == max) {
                result.add(car);
            }
        }
        return result;
    }
}