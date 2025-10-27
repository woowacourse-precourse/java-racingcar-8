package racingcar.util;

import racingcar.domain.Car;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CarFactory {

    public static List<Car> createCars(String input) {
        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        CarNameValidator.validate(names);
        return names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }
}
