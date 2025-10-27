package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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

    public List<Car> findWinners() {
        Car winner = cars.stream()
                .max((a,b) -> {
                    if (a.isFurtherThan(b)) return 1;
                    if (b.isFurtherThan(a)) return -1;
                    return 0;
                })
                .orElseThrow();

        return cars.stream()
                .filter(c -> c.isSamePosition(winner))
                .toList();
    }

}
