package racingcar.model;

public class Car {
    private final String name;
    private int location;

    private Car(String name, int location) {
        this.name = name;
        this.location = location;
    }

    public static Car of(String name, int location) {
        return new Car(name, location);
    }

    public void moveForward(int movingUnit) {
        this.location += movingUnit;
    }
}
