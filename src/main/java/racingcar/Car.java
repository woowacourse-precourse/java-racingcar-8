package racingcar;

public class Car {
    private final String name;
    private int moveCount;

    public Car(String name) {
        this.name = name;
    }

    public void moveForward() {
        moveCount++;
    }

    public int getMoveCount() {
        return moveCount;
    }
}
