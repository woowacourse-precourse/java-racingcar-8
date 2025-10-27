package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    private static final int MIN_RANDOM = 0;
    private static final int MAX_RANDOM = 9;
    private static final int MOVE_THRESHOLD = 4;

    @Override
    public boolean movable() {
        int n = Randoms.pickNumberInRange(MIN_RANDOM, MAX_RANDOM);
        return n >= MOVE_THRESHOLD;
    }
}