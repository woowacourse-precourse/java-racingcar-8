package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int STAY_LIMIT = 4;

    private final String name;
    private int moveCount = 0;

    public Car(String name) {
        this.name = name;
    }

    public void goOrStay() {
        int randomNum = Randoms.pickNumberInRange(0, 9);
        if (randomNum < STAY_LIMIT) return;
        this.moveCount += 1;
    }

    private String moveCountString() {
        return "-".repeat(Math.max(0, this.moveCount));
    }

    public String getCurrentStatus() {
        return String.format("%s : %s", this.name, this.moveCountString());
    }

    public String getName() {
        return this.name;
    }

    public int getMoveCount() {
        return this.moveCount;
    }
}
