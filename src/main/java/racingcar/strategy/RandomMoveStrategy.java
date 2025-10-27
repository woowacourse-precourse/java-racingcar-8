package racingcar.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public final class RandomMoveStrategy implements MoveStrategy {
    @Override
    public boolean moveable() {
        int n = Randoms.pickNumberInRange(0, 9);
        return n >= 4;
    }
}
