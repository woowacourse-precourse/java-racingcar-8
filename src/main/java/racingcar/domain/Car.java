package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MOVE_CONDITION = 4;
    private final String name;
    private int moveCount;

    public Car(String name) {
        this.name = name;
    }

    public void tryMoveForward() {
        if (shouldMove()) {
            moveForward();
        }
    }

    private boolean shouldMove() {
        return Randoms.pickNumberInRange(0, 9) >= MOVE_CONDITION;
    }

    public void moveForward() {
        moveCount++;
    }

    public String getName() {
        return name;
    }

    public int getMoveCount() {
        return moveCount;
    }
}
