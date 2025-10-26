package racingcar.domain;

import racingcar.domain.entity.Car;

import java.util.Arrays;
import java.util.List;

public class CarFactory {


    public static List<Car> makeCars(String[] carNames) {
        return Arrays.stream(carNames)
                .map(carName -> new Car(carName, 0))
                .toList();
    }

}
