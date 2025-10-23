package racingcar.domain;

public class Car {
    private final String name;

    public Car(String name) {
        this.name = name;
        this.validate();
    }

    public String getName() {
        return name;
    }

    private void validate() {
        if (name.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException();
        }
    }
}
