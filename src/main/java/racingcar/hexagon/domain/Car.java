package racingcar.hexagon.domain;

import java.util.Objects;
import java.util.StringJoiner;

public class Car implements Vehicle, Comparable<Car> {
    private final Name name;
    private final Driver driver;
    private Distance distance;

    private Car(Name name, Driver Driver, Distance distance) {
        this.name = name;
        this.driver = Driver;
        this.distance = distance;
    }

    public static Car newOf(Name name, Driver Driver) {
        return new Car(name, Driver, Distance.ZERO);
    }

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

    public Name getName() {
        return name;
    }

    public Car copy() {
        return new Car(name, driver, distance);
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
        return new StringJoiner(", ", Car.class.getSimpleName() + "[", "]")
                .add("name=" + name)
                .add("distance=" + distance)
                .toString();
    }
}
