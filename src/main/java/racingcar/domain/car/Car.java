package racingcar.domain.car;

public class Car {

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

}
