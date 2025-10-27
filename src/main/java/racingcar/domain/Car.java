package racingcar.domain;

import racingcar.domain.move.RandomMoveStrategy;

public final class Car {
    private final Name name;
    private Position position;

    private Car(Name name, Position position) {
        this.name = name;
        this.position = position;
    }

    public static Car of (String rawName) {
        return new Car(Name.of(rawName), Position.zero());
    }

    public void moveIf(RandomMoveStrategy strategy) {
        if (strategy.movable()) {
            position = position.advance();
        }
    }

    public String name() {
        return name.value();
    }

    public int position() {
        return position.value();
    }
}
