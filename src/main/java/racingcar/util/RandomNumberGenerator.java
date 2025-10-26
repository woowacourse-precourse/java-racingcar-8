package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator {

    private static final int RANGE_START = 0;
    private static final int RANGE_END = 9;

    public static int generateRandomNumber() {
        return Randoms.pickNumberInRange(RANGE_START, RANGE_END);
    }

}
