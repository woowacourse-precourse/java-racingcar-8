package racingcar.domain;

public class RacingCar {
    private static final int MOVE_CONDITION = 4;

    private final String carName;
    private final StringBuilder position;

    public RacingCar(String carName) {
        this.carName = carName;
        this.position = new StringBuilder();
    }

    public boolean isMoveable(int randomNumber) {
        return randomNumber >= MOVE_CONDITION;
    }

    public void move() {
        position.append("-");
    }

    public String getPosition() {
        return position.toString();
    }

    public String getCarName() {
        return carName;
    }
}
