package racingcar.util;

import java.util.Arrays;
import java.util.List;
import racingcar.constant.Constants;
import racingcar.model.Car;

public class Separators {
    public static List<Car> Car(List<String> carsNames) {
        if (carsNames.size() != carsNames.stream().distinct().count()) {
            throw new IllegalArgumentException();
        }
        return carsNames.stream().map(carName -> new Car.Builder().name(carName).build()).toList();
    }

    public static List<String> deleteEmpty(List<String> carNames) {
        return carNames.stream().map(String::trim).filter(carName -> !carName.isEmpty()).toList();
    }

    public static List<String> spiltToList(String carNames) {
        return Arrays.asList(carNames.split(Constants.CAR_SEPARATOR));
    }
}
