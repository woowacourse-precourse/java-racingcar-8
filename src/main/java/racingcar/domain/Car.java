package racingcar.domain;

public class Car {
    private String name;
    private int totalDistance = 0;

    public Car (String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getTotalDistance() {
        return totalDistance;
    }

    public void move() {
        totalDistance++;
    }

    public void stop() {

    }
}