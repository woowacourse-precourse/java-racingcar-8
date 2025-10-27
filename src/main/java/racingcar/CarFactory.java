package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class CarFactory {
    private final InputParser inputParser;

    public CarFactory(InputParser inputParser) {
        this.inputParser = inputParser;
    }

    public List<Car> buildCars(String rawNames) {
        List<String> names = inputParser.parseNames(rawNames);

        return names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }
}
