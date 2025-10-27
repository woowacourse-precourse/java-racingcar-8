package racingcar.entity;

import java.util.Objects;
import java.util.function.Predicate;

public class Car implements Comparable<Car> {
    private static final int MAX_NAME_LENGTH = 5;
    public static final String EXCEPTION_MESSAGE_MAXIMUM_NAME = "이름은 5자 이하만 가능합니다.";

    private final String name;
    private final Position position;

    public Car(String name, Position position) {
        validateName(name);
        this.name = name;
        this.position = position;
    }

    private void validateName(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(EXCEPTION_MESSAGE_MAXIMUM_NAME);
        }
    }

    public Car tryMove(Predicate<Car> condition) {
        if (condition.test(this)) {
            return move();
        }
        return this;
    }

    private Car move() {
        return new Car(name, position.moveForward());
    }

    public String name() {
        return name;
    }

    public String position() {
        StringBuilder sb = new StringBuilder(name).append(" : ");
        sb.append(position.toString());
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return Objects.equals(name, car.name) && Objects.equals(position, car.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, position);
    }

    @Override
    public int compareTo(Car o) {
        return position.compareTo(o.position);
    }
}
