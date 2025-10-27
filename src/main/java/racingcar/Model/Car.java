package racingcar.Model;

public class Car {
    private final String carName;
    private int moveStatus;

    public String getName() {
        return this.carName;
    }
    public int getMoveStatus() {
        return this.moveStatus;
    }
    public Car(String carName) {
        this.carName = carName;
        this.moveStatus = 0;
    }
    public void move() {
        this.moveStatus += 1;
    }
}
