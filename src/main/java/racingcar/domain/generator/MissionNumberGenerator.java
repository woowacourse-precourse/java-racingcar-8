package racingcar.domain.generator;

import camp.nextstep.edu.missionutils.Randoms;

public class MissionNumberGenerator implements NumberGenerator {

    @Override
    public int next() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
