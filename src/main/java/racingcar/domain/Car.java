package racingcar.domain;

public class Car {

    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    public static Car of(String name) {
        return new Car(name);
    }

    public String getName() {
        return name;
    }

    public void go() {
        position++;
    }

    public String toString() {
        return name + ":" + "-".repeat(position);
    }
}
