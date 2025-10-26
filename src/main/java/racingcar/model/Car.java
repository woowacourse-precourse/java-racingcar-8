package racingcar.model;

import racingcar.util.CarValidator;

public class Car {

    public static final int INITIAL_MOVE_COUNT_VALUE = 0;
    public static final String MOVE_MARK = "-";

    private final String name;
    private int moveCount = INITIAL_MOVE_COUNT_VALUE;

    public Car(String name) {
        CarValidator.validateName(name);
        this.name = name;
    }

    public void move() {
        moveCount++;
    }

    public String getName() {
        return name;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public String getResult() {
        return name + " : " + MOVE_MARK.repeat(moveCount);
    }
}
