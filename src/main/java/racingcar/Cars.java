package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Cars {
    private static final String CAR_NAMES_DELIMITER = ",";
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    public static Cars from(String userInput) {
        List<String> nameTokens = Arrays.stream(userInput.split(CAR_NAMES_DELIMITER))
                .toList();

        List<Car> cars = new ArrayList<>();
        for (String nameToken : nameTokens) {
            cars.add(new Car(nameToken));
        }

        return new Cars(cars);
    }

    public List<Car> getCars() {
        return cars;
    }
}
