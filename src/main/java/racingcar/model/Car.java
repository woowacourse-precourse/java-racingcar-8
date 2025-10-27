package racingcar.model;

public class Car {
    private static final int START_POSITION = 0;
    private static final int MOVE_STEP = 1;

    private String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = START_POSITION;
    }

    public void moveForward() {
        position += MOVE_STEP;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
