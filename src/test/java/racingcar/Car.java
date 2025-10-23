package racingcar;

public class Car {
    private final String name;

    private Car(String name) {
        this.name = name.trim();
        this.validate();
    }

    public static Car from(String input) {
        validate(input);
        return new Car(input);
    }

    @Override
    public String toString() {
        return name;
    }

    private static void validate(String input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }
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
