package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomUtil {
    private static final int MIN_RANDOM = 0;
    private static final int MAX_RANDOM = 9;

    private RandomUtil() {
        // 인스턴스화 방지
    }

    public static int getRandomNumber() {
        return Randoms.pickNumberInRange(MIN_RANDOM, MAX_RANDOM);
    }
}
