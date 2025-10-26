package racingcar.domain.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.policy.MoveStrategy;

public class Cars {

    private final List<Car> cars;

    public Cars(List<String> names) {
        validateNames(names);
        this.cars = createCars(names);
    }

    private List<Car> createCars(List<String> names) {
        List<Car> list = new ArrayList<>();
        for (String name : names) {
            list.add(new Car(name));
        }
        return list;
    }

    public List<Car> asUnmodifiableList() {
        return Collections.unmodifiableList(cars);
    }

    public void moveAll(MoveStrategy strategy) {
        validateStrategy(strategy);
        cars.forEach(car -> car.moveIf(strategy.canMove(car)));
    }

    public List<String> winners() {
        int max = cars.stream().mapToInt(Car::getPosition).max().orElse(0);
        return cars.stream()
            .filter(car -> car.getPosition() == max)
            .map(Car::getName)
            .collect(Collectors.toList());
    }

    private void validateNames(List<String> names) {
        if (names == null || names.isEmpty() || names.size() < 2) {
            throw new IllegalArgumentException("경기를 위해 최소 2개의 자동차를 입력해주세요.");
        }
        if (new HashSet<>(names).size() != names.size()) {
            throw new IllegalArgumentException("중복된 이름을 사용할 수 없습니다.");
        }
    }

    private void validateStrategy(MoveStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("이동 전략이 누락되었습니다.");
        }
    }
}
