package racingcar.entity;

public class Car {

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
}
