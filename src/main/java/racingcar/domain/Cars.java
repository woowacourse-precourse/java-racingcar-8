package racingcar.domain;

import racingcar.domain.exception.DuplicateCarNameException;
import racingcar.domain.exception.EmptyCarListException;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Cars {
    private static final int MAX_NAME_LENGTH = 5;
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateEmptyList(cars);
        validateDuplicateName(cars);
        this.cars = List.copyOf(cars);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    private void validateEmptyList(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new EmptyCarListException();
        }
    }

    private void validateDuplicateName(List<Car> cars) {
        Set<String> names = new HashSet<>();
        for (Car car : cars) {
            if (!names.add(car.getName())) {
                throw new DuplicateCarNameException(car.getName());
            }
        }
    }
}