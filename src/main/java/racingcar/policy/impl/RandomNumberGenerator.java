package racingcar.policy.impl;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.policy.NumberGenerator;

public class RandomNumberGenerator implements NumberGenerator {

    private static final int UPPER_BOUND = 9;
    private static final int LOWER_BOUND = 0;

    @Override
    public int next() {
        return Randoms.pickNumberInRange(LOWER_BOUND, UPPER_BOUND);
    }
}
