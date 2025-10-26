package racingcar.policy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy{

    private static final int MiN_RANGE = 0;
    private static final int MAX_RANGE = 9;
    private static final int THRESHOLD = 4;

    @Override
    public boolean movable() {
        int number = pick();
        return number >= THRESHOLD;
    }

    private int pick() {
        return Randoms.pickNumberInRange(MiN_RANGE, MAX_RANGE);
    }
}
