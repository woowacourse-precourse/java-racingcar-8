package racingcar.domain;

public class Car {
    private final String name;
    private int distance = 0;

    public Car(String name) {
        this.name = name;
    }

    public void forward(boolean step) {
        if (step)
            this.distance += 1;
    }

    public String getName() { return name; }
    public int getDistance() { return distance; }
}
