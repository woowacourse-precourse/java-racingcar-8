package racingcar.domain.entity;

import java.util.List;
import racingcar.domain.vo.Name;
import racingcar.policy.MoveStrategy;

public class Cars {
    private final List<Car> values;

    public Cars(List<Car> values) {
        this.values = values;
    }

    public List<Car> getValues() {
        return values;
    }

    public static Cars from(List<Name> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("최소 1대 이상의 자동차가 필요합니다.");
        }

        List<Car> cars = names.stream()
                .map(Car::of)
                .toList();
        return new Cars(cars);
    }

    public void moveAll(MoveStrategy moveStrategy) {
        for (Car car : values) {
            car.moveIf(moveStrategy.movable());
        }
    }
}
