package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Driver {

    private static final int MOVEMENT_VALUE = 4;

    private final Car car;

    public Driver(Car car) {
        this.car = car;
    }

    public void controlCar() {
        int randomValue = generateSignal();
        if (isMovable(randomValue)) {
            car.move();
        }
    }

    protected int generateSignal() {
        return Randoms.pickNumberInRange(0, 9);
    }

    private boolean isMovable(int randomValue) {
        return randomValue >= MOVEMENT_VALUE;
    }
}
