package racingcar.domain;

import racingcar.domain.value.CarName;
import racingcar.domain.value.Position;

public class Car {
    private static final int MOVE_THRESHOLD = 4;

    private final CarName name;
    private Position position;

    public Car(CarName name) {
        this.name = name;
        this.position = new Position(0);
    }

    public void tryMove(int random) {
        if (random >= MOVE_THRESHOLD) {
            this.position = position.moved();
        }
    }

    public String name() {
        return name.getValue();
    }

    public int positionValue() {
        return position.getValue();
    }
}