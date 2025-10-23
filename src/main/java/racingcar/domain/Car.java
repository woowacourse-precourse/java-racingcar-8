package racingcar.domain;

public class Car {

    private int position = 0;

    public void move(boolean canMove) {
        if (canMove) {
            position++;
        }
    }

    public int position() {
        return position;
    }
}
