package racingcar.domain.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import racingcar.domain.policy.MoveStrategy;

public class Cars {

    private final List<Car> cars;

    public Cars(List<String> names) {
        validateNames(names);
        this.cars = createCars(names);
    }

    private void validateNames(List<String> names) {
        if (names == null || names.isEmpty() || names.size() < 2) {
            throw new IllegalArgumentException("경기를 위해 최소 2개의 자동차를 입력해주세요.");
        }
        Set<String> seen = new HashSet<>();
        for (String name : names) {
            if (!seen.add(name)) {
                throw new IllegalArgumentException("중복된 이름을 사용할 수 없습니다.");
            }
        }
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

    public void moveAll(Predicate<Car> moveRule) {
        Objects.requireNonNull(moveRule, "이동 조건이 누락되었습니다.");
        for (Car car : cars) {
            boolean canMove = moveRule.test(car);
            car.moveIf(canMove);
        }
    }

    public void moveAll(MoveStrategy strategy) {
        Objects.requireNonNull(strategy, "이동 전략이 누락되었습니다.");
        for (Car car : cars) {
            boolean canMove = strategy.canMove(car);
            car.moveIf(canMove);
        }
    }

    public List<String> winners() {
        int max = cars.stream().mapToInt(Car::getPosition).max().orElse(0);
        List<String> result = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                result.add(car.getName());
            }
        }
        return result;
    }
}
