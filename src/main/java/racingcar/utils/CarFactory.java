package racingcar.utils;

import racingcar.domain.Car;

public class CarFactory {

    public static Car[] makeCars(String[] carNames) {
        Car[] cars = new Car[carNames.length];
        for (int i = 0; i < carNames.length; i++) {
            cars[i] = new Car(carNames[i]);
        }
        return cars;
    }
}
