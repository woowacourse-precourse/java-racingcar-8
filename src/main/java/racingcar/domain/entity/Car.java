package racingcar.domain.entity;

import racingcar.domain.vo.Name;
import racingcar.domain.vo.Position;

public class Car {
    private final Name name;
    private Position position;

    private Car(Name name, Position position) {
        this.name = name;
        this.position = position;
    }

    public static Car of(Name name) {
        return new Car(name, new Position(0));
    }

    public void moveIf(boolean movable) {
        if (movable) {
            position = position.advance();
        }
    }

    public Name getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }
}
