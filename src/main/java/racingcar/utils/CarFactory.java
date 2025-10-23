package racingcar.utils;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.CarName;

public class CarFactory {
    private static final String DELIMITER = ",";

    public List<Car> generateCars(String inputValue) {
        return Arrays.stream(splitCarNames(inputValue))
                .map(CarName::new)
                .map(Car::new)
                .toList();
    }

    private String[] splitCarNames(String inputValue) {
        return inputValue.split(DELIMITER);
    }
}
