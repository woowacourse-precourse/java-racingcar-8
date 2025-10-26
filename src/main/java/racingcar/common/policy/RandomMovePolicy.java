package racingcar.common.policy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMovePolicy implements MovePolicy {
    @Override
    public final boolean movable() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}

