package racingcar.provider;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberProvider implements NumberProvider {
    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 9;

    @Override
    public int generate() {
        return Randoms.pickNumberInRange(MIN_VALUE, MAX_VALUE);
    }
}

