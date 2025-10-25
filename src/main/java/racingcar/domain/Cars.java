package racingcar.domain;

import java.util.Arrays;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    private Cars(List<Car> cars) {
        validateDuplicated(cars);
        this.cars = cars;
    }

    public static Cars from(String inputText) {
        validateFormat(inputText);
        return new Cars(Arrays.stream(splitByComma(inputText))
                .map(String::trim)
                .map(Car::new)
                .toList()
        );
    }

    public void tryMoveAll() {
        cars.forEach(Car::tryMove);
    }

    private static String[] splitByComma(String inputText) {
        return inputText.split(",");
    }

    private static void validateFormat(String inputText) {
        if (inputText == null) {
            throw new IllegalArgumentException();
        }
    }

    private void validateDuplicated(List<Car> cars) {
        if (cars.stream().map(Car::getName).distinct().count() != cars.size()) {
            throw new IllegalArgumentException();
        }
    }

    public List<Car> getCars() {
        return cars;
    }
}
