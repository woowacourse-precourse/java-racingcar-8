package racingcar.repository;

import racingcar.domain.Car;

public class TestCarFactory {

    private static final int ALWAYS_MOVE_NUMBER = 5;

    public static Car createAndMoveCar(String name, int targetPosition) {
        Car car = new Car(name); // position 0에서 시작
        for (int i = 0; i < targetPosition; i++) {
            car.tryToMove(ALWAYS_MOVE_NUMBER);
        }
        return car;
    }
}
