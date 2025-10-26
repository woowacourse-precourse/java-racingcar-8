package racingcar.entity;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class Cars {
    private final List<Car> values;

    public Cars(List<Car> values) {
        this.values = values;
    }

    public Cars runRacing(int count, Predicate<Car> condition) {
        Cars result = new Cars(values);

        for (int i = 0; i < count; i++) {
            result = result.run(condition);
        }

        return result;
    }

    private Cars run(Predicate<Car> condition) {
        return new Cars(values.stream()
                .map(h -> h.tryMove(condition))
                .toList());
    }

    public List<Car> getWinner() {
        if (values.isEmpty()) {
            return List.of();   //todo 예외처리
        }

        Car winner = values.stream()
                .min(Car::compareTo)
                .orElseThrow(); //todo 예외 처리

        return values.stream()
                .filter(car -> car.compareTo(winner) == 0)
                .toList();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Cars cars = (Cars) o;
        return Objects.equals(values, cars.values);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(values);
    }
}
