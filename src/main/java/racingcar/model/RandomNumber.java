package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumber {
    private static int number;

    public RandomNumber() {
        this.number = -1;
    }

    public int pickRandom() {
        this.number = Randoms.pickNumberInRange(0, 9);
        return  this.number;
    }
}
