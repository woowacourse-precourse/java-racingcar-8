package racingcar.domain;

public class Car {
    private final String carName;
    private int position;

    public Car(String carName) {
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
