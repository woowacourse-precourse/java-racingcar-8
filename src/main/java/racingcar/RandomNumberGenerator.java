package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public interface RandomNumberGenerator {
    int next0to9();
}

class MissionUtilsRandomNumberGenerator implements RandomNumberGenerator {
    @Override
    public int next0to9() {
        return Randoms.pickNumberInRange(0, 9);
    }
}