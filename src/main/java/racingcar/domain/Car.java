package racingcar.domain;

import java.util.Objects;

public class Car implements Comparable<Car> {

    private static final int MOVE_THRESHOLD = 4;

    private final CarName name;
    private int position;

    public static Car of(CarName name) {
        return new Car(name);
    }

    private Car(CarName name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int number) {
        if (canMove(number)) {
            position++;
        }
    }

    public String nameAsString() {
        return name.toString();
    }

    private boolean canMove(int number) {
        return number >= MOVE_THRESHOLD;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(position);
    }

    @Override
    public int compareTo(Car o) {
        return Integer.compare(this.position, o.position);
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
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
