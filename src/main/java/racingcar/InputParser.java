package racingcar;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    private static final String DELIMITER = ",";

    public List<String> parserCarNames(String input) {
        List<String> carNames = Arrays.stream(input.split(DELIMITER))
                .toList();
        return carNames;
    }

    public List<Car> saveCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::new)
                .toList();
    }
}
