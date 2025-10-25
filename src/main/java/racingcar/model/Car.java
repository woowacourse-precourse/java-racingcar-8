package racingcar.model;

import racingcar.model.vo.CarName;

public class Car {
    private final CarName name;
    private final Position position;

    private Car(final CarName name) {
        this.name = name;
        this.position = Position.zero();
    }

    public static Car of(final CarName name) {
        return new Car(name);
    }

    public void moveIfPossible(final MoveStrategy moveStrategy) {
        if (moveStrategy.moveable())
            position.increase();
    }

    public CarName getName() {
        return name;
    }

    public int positionValue() {
        return position.value();
    }
}
