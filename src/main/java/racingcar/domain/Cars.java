package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Cars {

    private final List<Car> values;

    private Cars(final List<Car> cars) {
        this.values = new ArrayList<>(cars);
    }

    public static Cars of(final List<Car> cars) {
        if (cars == null) {
            throw new IllegalArgumentException("cars must not be null");
        }
        return new Cars(cars);
    }

    public static Cars empty() {
        return new Cars(Collections.emptyList());
    }

    public List<Car> values() {
        return Collections.unmodifiableList(values);
    }
}