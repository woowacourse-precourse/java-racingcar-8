package racingcar.model;

import java.util.Objects;

public class Car {

    private final String name;
    private final int moveCount;

    public Car(String name, int moveCount) {
        this.name = name;
        this.moveCount = moveCount;
    }

    public String getName() {
        return name;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public Car increaseMoveCount() {
        return new Car(name, moveCount + 1);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return moveCount == car.moveCount && Objects.equals(name, car.name);
    }
}
