package racingcar.model;

public class Car {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;
    private static final int START_POSITION = 0;

    private final CarName name;
    private CarPosition position;

    public Car(String nameInput) {
        this.name = new CarName(nameInput);
        this.position = new CarPosition(START_POSITION);
    }
}
