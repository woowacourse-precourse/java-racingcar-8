package racingcar.model;

public class Car {
    private String carName;
    private int moving;

    public Car(String carName) {
        validate(carName);

        this.carName = carName;
        this.moving = 0;
    }

    private void validate(String carName) {
        if (carName.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자를 넘기만 안됩니다.");
        }
    }

    public String getCarName() {
        return carName;
    }

    public int getMoving() {
        return moving;
    }

    public void addMoving() {
        this.moving++;
    }
}
