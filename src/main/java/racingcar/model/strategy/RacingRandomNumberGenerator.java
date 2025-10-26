package racingcar.model.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingRandomNumberGenerator implements NumberGenerator {

    private static final int MINIMUM_RACING_NUMBER = 0;
    private static final int MAXIMUM_RACING_NUMBER = 9;

    @Override
    public int generate() {
        return Randoms.pickNumberInRange(MINIMUM_RACING_NUMBER, MAXIMUM_RACING_NUMBER);
    }
}
