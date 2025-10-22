package racingcar;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;

    private String name;

    public Car(String name) {
        this.name = validate(name);
    }

    private String validate(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
        return name;
    }

    public String getName() {
        return name;
    }
}
