package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private final String name;
    private int moveCount;

    public Car(String name) {
        this.name = name;
        this.moveCount = 0;
    }

    public String getName() {
        return name;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public void randomMove() {
        int randomInt = Randoms.pickNumberInRange(0, 9);

        if (randomInt >= 4) {
            moveCount++;
        }
    }

    public String toString() {
        String result = this.name + " : ";

        for (int i = 0; i < moveCount; i++) {
            result += "-";
        }

        return result;
    }
}
