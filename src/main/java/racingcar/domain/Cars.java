package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {

    private final List<Car> values;

    private Cars(List<Car> values) {
        this.values = values;
    }

    public static Cars from(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 목록이 비어 있습니다.");
        }
        List<Car> cars = names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
        return new Cars(cars);
    }

    public void moveAll(MoveStrategy strategy, java.util.function.IntSupplier numberSupplier) {
        for (Car car : values) {
            car.move(strategy, numberSupplier.getAsInt());
        }
    }

    public List<Car> asList() {
        return Collections.unmodifiableList(values);
    }

    public int size() {
        return values.size();
    }

    // ===== 우승자 계산 =====
    public int maxPosition() {
        return values.stream()
                .map(Car::position)
                .max(Comparator.naturalOrder())
                .orElse(0);
    }

    public List<Car> winners() {
        int max = maxPosition();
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
