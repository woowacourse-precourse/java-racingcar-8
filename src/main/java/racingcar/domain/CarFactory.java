package racingcar.domain;

import racingcar.entity.Car;

import java.util.Arrays;

public class CarFactory {


    public static void makeCars(String[] carNames) {
        Arrays.stream(carNames)
                .map(carName -> new Car(carName, 0))
                .toList();
    }

}
