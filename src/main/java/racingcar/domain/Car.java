package racingcar.domain;

public class Car {
    private static final int MOVE_CONDITION = 4;
    private final CarName name;
    private Position position;

    public Car(CarName name) {
        this.name = name;
        this.position = new Position();
    }

    public String getName() {
        return name.getName();
    }

    public Position getPosition() {
        return position;
    }

    public void move(int randomNumber) {
        if (canMove(randomNumber)) {
            this.position = this.position.moveForward();
        }
    }

    private boolean canMove(int randomNumber) {
        return randomNumber >= MOVE_CONDITION;
    }
}
