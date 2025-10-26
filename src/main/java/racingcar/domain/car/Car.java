package racingcar.domain.car;

import java.util.Objects;

public class Car {
    private final Name name;
    private MoveCount moveCount;

    public Car(Name name) {
        this.name = name;
        this.moveCount = MoveCount.zero();
    }

    public void move() {
        this.moveCount = moveCount.increase();
    }

    public Name getName() {
        return name;
    }

    public MoveCount getMoveCount() {
        return moveCount;
    }

    public boolean isMoveCountEqualTo(MoveCount other) {
        return this.moveCount.equals(other);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Car car)) return false;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
