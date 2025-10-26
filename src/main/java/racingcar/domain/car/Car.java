package racingcar.domain.car;

public class Car {
    private final CarName name;
    private final Position position;

    private Car(CarName name, Position position) {
        this.name = name;
        this.position = position;
    }

    public static Car create(String name) {
        return new Car(new CarName(name), Position.init());
    }

    public String getName() {
        return name.toString();
    }

    public int getPosition() {
        return position.getValue();
    }
}
