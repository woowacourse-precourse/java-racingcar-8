package racingcar.model.domain;

public class RacingCar {
    private final String name;
    private int distance = 0;

    public String getName() {
        return this.name;
    }

    public int getDistance() {
        return this.distance;
    }

    public RacingCar(String name) {
        this.name = name;
    }

    public void move() {
        this.distance++;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(distance);
    }
}
