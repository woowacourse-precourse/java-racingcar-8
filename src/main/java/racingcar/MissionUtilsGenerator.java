package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public final class MissionUtilsGenerator implements NumberGenerator {
    @Override
    public int next0to9() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
