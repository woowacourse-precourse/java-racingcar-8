package racingcar;

public class Car {

    private final CarName name;
    private final MoveStrategy moveStrategy;
    private final Position position;

    private Car(CarName name, MoveStrategy moveStrategy) {
        this.name = name;
        this.moveStrategy = moveStrategy;
        this.position = new Position();
    }

    public static Car of(String carName, MoveStrategy moveStrategy) {
        return new Car(CarName.of(carName), moveStrategy);
    }

    public void tryMoveForward() {
        if (moveStrategy.canMove()) {
            position.goForward();
        }
    }

    public String getName() {
        return name.toString();
    }

    public int getPosition() {
        return position.getInt();
    }

}
