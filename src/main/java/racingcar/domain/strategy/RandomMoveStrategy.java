package racingcar.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public final class RandomMoveStrategy implements MoveStrategy {
    private static final int MIN = 0;
    private static final int MAX = 9;
    private static final int THRESHOLD = 4;

    @Override
    public boolean movable() {
        int n = Randoms.pickNumberInRange(MIN, MAX);
        return n >= THRESHOLD;
    }
}
