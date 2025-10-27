package racingcar.validation;

import static racingcar.validation.Exceptions.NOT_ENOUGH_CARS;

import java.util.List;
import racingcar.domain.Car;

public class CarsValidator implements Validator<List<Car>> {
    private static final int MIN_CARS_AMOUNT = 2;

    @Override
    public void validate(List<Car> cars) {
        validateCarsSize(cars);
    }

    private void validateCarsSize(List<Car> cars) {
        if (cars.size() < MIN_CARS_AMOUNT) {
            throw new IllegalArgumentException(NOT_ENOUGH_CARS.getMessage());
        }
    }
}
