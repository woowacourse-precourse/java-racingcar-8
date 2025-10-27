package racingcar.domain;

import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_DUPLICATE;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Cars {

    private final List<Car> cars;

    public static Cars of(List<Car> cars) {
        validateDuplicate(cars);
        return new Cars(cars);
    }

    private Cars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    private static void validateDuplicate(List<Car> cars) {
        Set<Car> uniqueCars = new HashSet<>(cars);
        if (uniqueCars.size() != cars.size()) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_DUPLICATE.getMessage());
        }
    }
}
