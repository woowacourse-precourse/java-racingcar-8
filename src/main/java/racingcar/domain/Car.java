package racingcar.domain;

public class Car {
    private final Name name;
    private final Position position;

    public Car(String name) {
        this.name = new Name(name);
        this.position = new Position();
    }

    public void move(MoveStrategy moveStrategy) {
        if (moveStrategy.isMovable()) {
            position.move();
        }
    }

    public String getCurrentStatusString() {
        return name.toString() + " : " + position.asDashes();
    }

    public Position getMaxPosition(Position maxPosition) {
        if (position.compareTo(maxPosition) > 0) {
            return this.position;
        }
        return maxPosition;
    }

    public boolean isWinner(Position maxPosition) {
        return position.compareTo(maxPosition) == 0;
    }

    public String getNameString() {
        return name.toString();
    }
}
