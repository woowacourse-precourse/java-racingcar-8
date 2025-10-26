package racingcar.entity;

import java.util.Comparator;

public class Car implements Comparable<Car> {

    private final String name;
    private int distance;


    public Car(String name, int distance) {
        this.name = name;
        this.distance = distance;
    }

    public void move() {
        distance = distance + 1;
    }

    public Boolean isWinner(int maxDistance) {
        return distance == maxDistance;
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }


    @Override
    public String toString() {
        return name + " : " + "-".repeat(distance);
    }


    @Override
    public int compareTo(Car o) {
        return this.getDistance() - o.getDistance();
    }
}
