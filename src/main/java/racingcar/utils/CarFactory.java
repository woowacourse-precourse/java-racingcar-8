package racingcar.utils;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.Cars;

public class CarFactory {
    private static final String DELIMITER = ",";

    public Cars generateCars(String inputValue) {
        List<Car> carList = Arrays.stream(splitCarNames(inputValue))
                .map(Car::new)
                .toList();

        return new Cars(carList);
    }

    private String[] splitCarNames(String inputValue) {
        return inputValue.split(DELIMITER);
    }
}
