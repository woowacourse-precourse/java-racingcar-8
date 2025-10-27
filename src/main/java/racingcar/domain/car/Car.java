package racingcar.domain.car;

public class Car {

    public static final String CAR_INFORMATION_FORMAT = "%s : %s";

    private final CarName name;
    private final Engine engine;
    private Position position;

    private Car(String name, Engine engine) {
        this.name = CarName.from(name);
        this.engine = engine;
        this.position = Position.from();
    }

    public static Car of(String carName, Engine engine) {
        return new Car(carName, engine);
    }

    public void tryToMove() {
        engine.refuel();
        if (engine.canRun()) {
            drive();
        }
    }

    private void drive() {
        position = position.move();
    }

    public int compareTo(Car car) {
        return this.position.compareTo(car.position);
    }

    public boolean isJoint(Car car) {
        return this.position.equals(car.position);
    }

    public String toCarName() {
        return name.toString();
    }

    @Override
    public String toString() {
        return String.format(CAR_INFORMATION_FORMAT, name, position);
    }

}
