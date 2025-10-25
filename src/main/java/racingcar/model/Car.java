package racingcar.model;

import racingcar.model.vo.CarName;
import racingcar.model.vo.Position;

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

    public CarName getName() {
        return name;
    }
}
