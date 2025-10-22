package racingcar.domain.car;

import java.util.Objects;

public class Car {
    private final Name name;
    private MoveCount moveCount;

    public Car(String name) {
        this.name = new Name(name);
        this.moveCount = new MoveCount(0);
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
    public String name() {
        return getName().getName();
    }
    public int moveCount() {
        return getMoveCount().getCount();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Car car)) return false;
        return Objects.equals(name, car.name) && Objects.equals(moveCount, car.moveCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, moveCount);
    }
}
