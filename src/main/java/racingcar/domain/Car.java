package racingcar.domain;

import java.util.Objects;

public class Car {

    private String name; // 차 이름
    private int distance; // 이동한 거리

    private Car(String name) {
        this(name, 0);
    }

    private Car(String name, int distance) {
        this.name = name;
        this.distance = distance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return name;
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    public void move() {
        distance++;
    }

    public static Car of(String name) {
        return new Car(name);
    }

}
