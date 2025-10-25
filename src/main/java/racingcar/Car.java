package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name;
    private int distance;

    public Car(String name) {
        this.name = name;
        this.distance = 0;
    }

    public void move(int randomInt) {
        if (isMove(randomInt)) {
            distance += 1;
        }
    }

    private boolean isMove(int randomInt) {
        return randomInt >= 4;
    }

    public void printResult() {
        System.out.println(this.name + " : " + "-".repeat(this.distance));
    }
}
