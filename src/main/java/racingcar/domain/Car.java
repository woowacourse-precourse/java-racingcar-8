package racingcar.domain;

public class Car {
    private final CarName carName;
    private Position position;

    public Car(String carName) {
        this.carName = new CarName(carName);
        this.position = new Position();
    }

    public String getCarName() {
        return carName.getName();
    }

    public int getPosition() {
        return position.getCount();
    }
}
