package racingcar.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    private static final int MIN_RANGE = 0;
    private static final int MAX_RANGE = 9;
    private static final int MIN_MOVE_CONDITION = 4;

    @Override
    public boolean shouldMove() {
        return Randoms.pickNumberInRange(MIN_RANGE, MAX_RANGE) >= MIN_MOVE_CONDITION;
    }
}
