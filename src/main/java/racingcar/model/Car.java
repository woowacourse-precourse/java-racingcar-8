package racingcar.model;

public class Car {
    private final String name;

    Car(String name) {
        validate(name);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private void validate(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("이름은 다섯자까지");
        }
        if (name.isEmpty()) {
            throw new IllegalArgumentException("이름은 공백불가");
        }
    }

}
