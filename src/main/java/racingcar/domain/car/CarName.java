package racingcar.domain.car;

public class CarName {

    private final String value;

    private CarName(String value) {
        this.value = value;
    }

    public static CarName from(String name) {
        return new CarName(name);
    }

    @Override
    public String toString() {
        return value;
    }

}
