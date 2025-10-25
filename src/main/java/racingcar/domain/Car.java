package racingcar.domain;

public class Car {

    private final String name;

    public Car(String name) {
        this.name = name;
    }

    public static Car of(String name) {
        return new Car(name);
    }

    public String getName() {
        return name;
    }
}
