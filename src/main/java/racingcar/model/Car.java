package racingcar.model;

import java.util.Objects;

public class Car {
    private final CarName carName;
    private int position;

    public Car(CarName carName) {
        this.carName = Objects.requireNonNull(carName);
        this.position = 0;
    }

    public void move() {
        position = position + 1;
    }

    public String getCarName() {
        return carName.getCarName();
    }

    public int getPosition() {
        return position;
    }


}
