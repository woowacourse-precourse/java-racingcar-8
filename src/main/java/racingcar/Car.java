package racingcar;

public class Car {
    private final String name;
    private long location;

    public Car(String name) {
        this.name = name;
        this.location = 0;
    }

    public String getName() {
        return name;
    }

    public long getLocation() {
        return location;
    }
}
