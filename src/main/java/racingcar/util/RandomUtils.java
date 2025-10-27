package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public final class RandomUtils {

    private RandomUtils() {}

    public static int generateRandomNumber(int start, int end) {
        return Randoms.pickNumberInRange(start, end);
    }
}
