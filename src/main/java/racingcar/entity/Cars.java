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
