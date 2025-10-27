package racingcar.domain;

public class Car {
    private static final int MOVE_DECISION_NUM = 4;

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int randomNum) {
        if (randomNum >= MOVE_DECISION_NUM) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
