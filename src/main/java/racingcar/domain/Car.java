package racingcar.domain;

public class Car {

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    private Car(String name, int position) {
        this.name = name;
        this.position = position;
    }

    public void moveIfAllowed(boolean canMove) {
        if (canMove) {
            position += 1;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public Car copySnapshot() {
        return new Car(this.name, this.position);
    }
}
