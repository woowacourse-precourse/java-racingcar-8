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

    public CarName carName() {
        return name;
    }

    public Position position() {
        return position;
    }

    public Car movePosition(int distance) {
        Position newPosition = position.move(distance);
        return new Car(name, newPosition);
    }
}
