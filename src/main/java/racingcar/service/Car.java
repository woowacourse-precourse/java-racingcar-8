package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int STAY_LIMIT = 4;

    String name;
    int moveCount = 0;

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

    public String status() {
        return String.format("%s : %s", this.name, this.moveCountString());
    }
}
