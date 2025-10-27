package racingcar.factory;

import racingcar.domain.Car;
import racingcar.validator.CarNameValidator;

import java.util.List;
import java.util.stream.Collectors;

public class CarFactory {
    public static List<Car> parseCars(String input) {
        List<String> validNames = CarNameValidator.parseValidatedNames(input);

        return validNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }
}
