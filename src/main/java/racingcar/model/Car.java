package racingcar.model;

public class Car {
    private static final int MOVING_FORWARD = 4;
    private static final int START_POSITION = 0;
    private static final String MSG_COLON = " : ";
    private static final String MSG_DASH = "-";
    private static final String MSG_REST = ",";

    private final CarName name;
    private CarPosition position;

    public Car(String nameInput) {
        this.name = new CarName(nameInput);
        this.position = new CarPosition(START_POSITION);
    }

    public String getName() {
        return this.name.value();
    }

    public int getPosition() {
        return this.position.value();
    }

    public void moveForward(int randomNumber) {
        if (randomNumber >= MOVING_FORWARD) {
            this.position = this.position.increment();
        }
    }

    public boolean isPosition(int position) {
        return this.position.value() == position;
    }

    public racingcar.dto.CarStatusDto toStatusDto() {
        return new racingcar.dto.CarStatusDto(this.name.value(), this.position.value());
    }
}
