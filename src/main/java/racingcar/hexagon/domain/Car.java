package racingcar.hexagon.domain;

import java.util.Objects;

public record Car(Name name, Driver driver, Distance distance) implements Vehicle<Car>, Comparable<Car> {

    public static Car newOf(Name name, Driver Driver) {
        return new Car(name, Driver, Distance.ZERO);
    }

    public Car drive() {
        return driver.drive(this);
    }

    @Override
    public Car move() {
        return new Car(name, driver, distance.increase());
    }

    @Override
    public Car stop() {
        return this;
    }

    public boolean hasEqual(Distance target) {
        return distance.equals(target);
    }

    @Override
    public int compareTo(Car other) {
        return distance.compareTo(other.distance);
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
}
