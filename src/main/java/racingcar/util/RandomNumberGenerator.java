package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator {
    public static final int MIN = 0;
    public static final int MAX = 9;

    public static int get() {
        return Randoms.pickNumberInRange(MIN, MAX);
    }
}
