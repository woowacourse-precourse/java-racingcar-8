package racingcar;

import java.util.Arrays;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    private Cars(List<Car> cars) {
        this.cars = cars;
        validate();
    }

    public static Cars from(String inputText) {
        validate(inputText);
        return new Cars(Arrays.stream(inputText.split(","))
                .map(Car::from)
                .toList()
        );
    }

    public List<Car> getCars() {
        return cars;
    }

    private static void validate(String inputText) {
        if (inputText == null) {
            throw new IllegalArgumentException();
        }
    }

    private void validate() {
        if (cars.stream().map(Car::toString).distinct().count() != cars.size()) {
            throw new IllegalArgumentException();
        }
    }
}
