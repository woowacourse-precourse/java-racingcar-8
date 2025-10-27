package racingcar.domain;

import java.util.Collections;
import java.util.List;

public class Cars {

    private Cars(List<Car> cars) {
    }

    public static Cars of(List<Car> cars) {
        throw new UnsupportedOperationException("아직 미구현");
    }

    public static Cars empty() {
        throw new UnsupportedOperationException("아직 미구현");
    }

    public List<Car> values() {
        return Collections.emptyList();
    }
}
