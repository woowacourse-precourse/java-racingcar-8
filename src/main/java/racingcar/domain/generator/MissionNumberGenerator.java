package racingcar.domain.generator;

import camp.nextstep.edu.missionutils.Randoms;

public class MissionNumberGenerator implements NumberGenerator {

    private static final int MIN = 0;
    private static final int MAX = 9;

    @Override
    public int next() {
        return Randoms.pickNumberInRange(MIN, MAX);
    }
}
