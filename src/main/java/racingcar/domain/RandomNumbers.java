package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumbers {
    private static final int START_RANDOM_NUMBER = 1;
    private static final int END_RANDOM_NUMBER = 9;

    public int getRandomNumber() {
        return Randoms.pickNumberInRange(START_RANDOM_NUMBER,END_RANDOM_NUMBER);
    }
}
