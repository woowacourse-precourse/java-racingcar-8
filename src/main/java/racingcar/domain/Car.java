package racingcar.domain.car;

import racingcar.domain.move.MoveStrategy;

public class Car {

    private final String driverName;
    private int position;

    private Car(String driverName) {
        this.driverName = driverName;
        this.position = 0;
    }

    public static Car of(String driverName) {
        return new Car(driverName);
    }

    public void attemptToMove(MoveStrategy strategy) {
        strategy.move(this);
    }

    public void moveForward() {
        position++;
    }

    public String getDriverName() {
        return driverName;
    }

    public int getPosition() {
        return position;
    }
}