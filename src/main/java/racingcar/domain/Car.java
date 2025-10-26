package racingcar.domain;

public class Car {

    private final String name;
    private int currentPosition;

    public Car(String name) {
        this.name = name;
        currentPosition = 0;
    }

    public int getCurrentPosition() {
        return this.currentPosition;
    }

    public void moveForward() {
        this.currentPosition++;
    }

}
