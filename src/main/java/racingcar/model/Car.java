package racingcar.model;

import racingcar.model.vo.CarName;
import racingcar.model.vo.Position;

public class Car {
    private final CarName name;
    private Position position;

    private Car(final CarName name) {
        this.name = name;
        this.position = Position.zero();
    }

    public static Car of(final CarName name) {
        return new Car(name);
    }

    public void moveIfPossible(final MoveStrategy moveStrategy) {
        if (moveStrategy.movable()) {
            position = position.increase();
        }
    }

    public CarName carName() {
        return name;
    }

    public Position position() {
        return position;
    }

    public boolean isSamePosition(final Position otherPosition) {
        return this.position().equals(otherPosition);
    }
}
