package racingcar;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.utility.InputParser;

public class CarFactory {

    public List<Car> buildCars(String rawNames) {
        List<String> names = InputParser.parseNames(rawNames);

        return names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }
}
