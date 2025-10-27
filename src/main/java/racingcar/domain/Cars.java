package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;

import java.util.*;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;

public class Cars {

    private final List<Car> values;

    private Cars(List<Car> values) {
        this.values = List.copyOf(values); // ← 방어적 복사로 내부 불변 보관
    }

    public static Cars from(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 목록이 비어 있습니다.");
        }
        final List<Car> cars = names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
        return new Cars(cars);
    }

    public void moveAll(MoveStrategy strategy, IntSupplier numberSupplier) {
        for (Car car : values) {
            car.move(strategy, numberSupplier.getAsInt());
        }
    }

    /** 외부로는 항상 수정 불가 뷰를 제공 */
    public List<Car> asList() {
        return Collections.unmodifiableList(values);
    }

    public int maxPosition() {
        return values.stream()
                .mapToInt(Car::position) // ← primitive stream으로 미세 일관화
                .max()
                .orElse(0);
    }

    public List<Car> winners() {
        final int max = maxPosition();
        return values.stream()
                .filter(car -> car.position() == max)
                .collect(Collectors.toList());
    }

    public List<String> winnerNames() {
        return winners().stream()
                .map(Car::name)
                .collect(Collectors.toList());
    }
}
