package racingcar.policy;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.MovePolicy;

public class RandomMovePolicy implements MovePolicy {

    @Override
    public boolean canMove() {
        int n = Randoms.pickNumberInRange(0, 9);
        if (n >= 4) {
            return true;
        }
        return false;
    }
}
