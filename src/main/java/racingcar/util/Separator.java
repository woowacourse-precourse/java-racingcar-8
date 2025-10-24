package racingcar.util;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import racingcar.constant.Constants;
import racingcar.model.Car;

public class Separator {
    public static Map<String, Car> Car(List<String> carsNames) {
        Map<String, Car> cars = new HashMap<>();
        for (String carName : carsNames) {
            if (cars.containsKey(carName)) {
                throw new IllegalArgumentException();
            }
            cars.put(carName, new Car.Builder().name(carName).build());
        }
        return cars;
    }

    public static List<String> deleteEmpty(String carNames) {
        List<String> cars = Arrays.asList(carNames.split(Constants.CAR_SEPARATOR));
        return cars.stream().filter(car -> !car.trim().isEmpty()).toList();
    }
}
