package racingcar.domain.move;

import camp.nextstep.edu.missionutils.Randoms;

public final class RandomMoveStrategy implements MoveStrategy {
    private static final int LOWER = 0;
    private static final int UPPER = 9;
    private static final int THRESHOLD = 4;

    public boolean movable() {
        int n = Randoms.pickNumberInRange(LOWER, UPPER);
        return n >= THRESHOLD;
    }
}
