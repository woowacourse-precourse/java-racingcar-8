package racingcar.model;

import java.util.Objects;
import racingcar.model.rule.MoveRule;

public class Car {

    private static final int STEP = 1;

    private final Name name;
    private int position;

    public Car(String name) {
        this.name = new Name(name);
        this.position = 0;
    }

    public Car(String name, int position) {
        this.name = new Name(name);
        this.position = position;
    }

    public void tryMove(MoveRule moveRule) {
        if (moveRule.canMove()) {
            move();
        }
    }

    public void move() {
        position += STEP;
    }

    public String getName() {
        return name.getValue();
    }

    public int getPosition() {
        return position;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return Objects.equals(getName(), car.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
