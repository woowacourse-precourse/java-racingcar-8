package racingcar;

public class Car {
    private final int MOVE_THRESHOLD_INCLUSIVE = 4;

    private String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    private void moveForward() {
        this.position++;
    }

    public void tryMove(int randomNumber) {
        if (randomNumber >= MOVE_THRESHOLD_INCLUSIVE) {
            moveForward();
        }
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(position);
    }

}
