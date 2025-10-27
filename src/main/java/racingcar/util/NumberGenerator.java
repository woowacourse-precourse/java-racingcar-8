package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class NumberGenerator {
    private final static int START_RANDOM_NUMBER = 0;
    private final static int END_RANDOM_NUMBER = 9;

    private NumberGenerator() {}

    public static Integer getRandomNumber() {
        return Randoms.pickNumberInRange(START_RANDOM_NUMBER, END_RANDOM_NUMBER);
    }
}
