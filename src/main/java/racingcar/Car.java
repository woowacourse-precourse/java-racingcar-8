package racingcar;

public class Car {
    private final String name;

    public Car(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException();
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException();
        }

        this.name = name;
    }
}
