package racingcar;

import java.util.Arrays;
import java.util.List;

public class Cars {
    private List<Car> cars;
    private static final String DELIMITER = ",";

    public Cars(String input) {
        List<String> carNames = parserCarNames(input);
        this.cars = saveCars(carNames);
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }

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
