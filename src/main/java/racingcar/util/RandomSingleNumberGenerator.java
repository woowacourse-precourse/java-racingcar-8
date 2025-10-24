package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public final class RandomSingleNumberGenerator {

    private static final int START_INCLUSIVE = 0;
    private static final int END_INCLUSIVE = 9;

    private RandomSingleNumberGenerator() {
    }

    public static int generate() {
        return Randoms.pickNumberInRange(START_INCLUSIVE, END_INCLUSIVE);
    }
}
