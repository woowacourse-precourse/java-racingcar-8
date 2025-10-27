package racingcar.adapter.random;

import racingcar.port.NumberGenerator;

public final class MissionUtilsNumberGenerator implements NumberGenerator {
    public int pick0to9() {
        return camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9);
    }
}