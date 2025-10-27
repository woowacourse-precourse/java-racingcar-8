package racingcar.domain.support;

import camp.nextstep.edu.missionutils.Randoms;

public class MissionUtilsNumberGenerator implements NumberGenerator {
    @Override
    public int nextInt0to9() {
        return Randoms.pickNumberInRange(0, 9);
    }
}