package racingcar.domain;

public class Car {
    private static final int MOVE_JUDGE_NUMBER = 4;

    private final CarName carName;
    private Position position;

    public Car(String carName) {
        this.carName = new CarName(carName);
        this.position = new Position();
    }

    public Car(String carName, int position) {
        this.carName = new CarName(carName);
        this.position = new Position(position);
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

    public boolean isWinner(int maxPosition) {
        return maxPosition == position.getCount();
    }
}
