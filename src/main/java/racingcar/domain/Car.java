package racingcar.domain;

import racingcar.util.CarNameValidator;

public class Car {
    private final String carName;
    private int position;

    public Car(String carName) {
        CarNameValidator.validate(carName);
        this.carName = carName;
        this.position = 0;
    }

    public String getCarName() {
        return this.carName;
    }

    public int getPosition(){
        return this.position;
    }

    public void moveForward(){
        this.position++;
    }
}
