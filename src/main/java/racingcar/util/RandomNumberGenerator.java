package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public final class RandomNumberGenerator {
    private RandomNumberGenerator() {}

    public static int generateInRange(int start, int end) {
        return Randoms.pickNumberInRange(start, end);
    }
}