package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator implements NumberGenerator {
    private static final int MIN = 0;
    private static final int MAX = 9;

    @Override
    public int next() {
        return Randoms.pickNumberInRange(MIN, MAX);
    }
}
