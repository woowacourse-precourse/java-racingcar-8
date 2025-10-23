package racingcar.hexagon.domain;

import java.util.Objects;
import java.util.StringJoiner;

public class Car implements Vehicle, Comparable<Car> {
    private final Name name;
    private final Driver driver;
    private Distance distance = Distance.ZERO;

    private Car(Name name, Driver Driver) {
        this.name = name;
        this.driver = Driver;
    }

    public static Car of(Name name, Driver Driver) {
        return new Car(name, Driver);
    }

    @Override
    public void drive() {
        driver.drive(this);
    }

    @Override
    public void move() {
        distance = distance.increase();
    }

    @Override
    public void stop() {
    }

    public Distance getDistance() {
        return distance;
    }

    public boolean isMoved() {
        return !distance.equals(Distance.ZERO);
    }

    public boolean hasEqual(Distance target) {
        return distance.equals(target);
    }

    public Name getName() {
        return name;
    }

    public Car copy() {
        Car copied = Car.of(name, driver);
        copied.distance = distance;
        return copied;
    }

    @Override
    public int compareTo(Car other) {
        Distance otherDistance = other.distance;
        return distance.compareTo(otherDistance);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", getClass().getSimpleName() + "[", "]")
                .add("name=" + name)
                .add("distance=" + distance)
                .toString();
    }
}
