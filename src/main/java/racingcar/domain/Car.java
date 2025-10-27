package racingcar.domain;

public class Car {
    private String name;
    private int position;

    private static final int MOVE_STEP = 1;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        this.position += MOVE_STEP;
    }
}
