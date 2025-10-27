package racingcar.domain;

public class Name {
    private final String carName;

    private Name(String carName) {
        this.carName = carName;
    }

    public static Name create(String name) {
        return new Name(name);
    }

    public String getCarName() {
        return carName;
    }
}
