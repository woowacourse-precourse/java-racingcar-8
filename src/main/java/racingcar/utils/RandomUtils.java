package racingcar.utils;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomUtils {
    private static final int MIN_RANDOM = 0;
    private static final int MAX_RANDOM = 9;

    private RandomUtils() {}

    public static int getRandomNumber() {
        return Randoms.pickNumberInRange(MIN_RANDOM, MAX_RANDOM);
    }
}
