package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Cars {

    private final List<Car> values;

    public Cars(List<Car> cars) {
        this.values = Collections.unmodifiableList(new ArrayList<>(cars));
    }

    public List<Car> asList() {
        return values;
    }
}
