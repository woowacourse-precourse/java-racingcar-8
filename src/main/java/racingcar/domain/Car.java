package racingcar.domain;

public class Car {
    private static final int MOVE_JUDGE_NUMBER = 4;

    private final CarName carName;
    private Position position;

    public Car(String carName) {
        this.carName = new CarName(carName);
        this.position = new Position();
    }

    public String getCarName() {
        return carName.getName();
    }

    public int getPosition() {
        return position.getCount();
    }

    public void moveOrStop(int number) {
        if (number >= MOVE_JUDGE_NUMBER) {
            this.position = position.moveForward();
        }
    }
}
