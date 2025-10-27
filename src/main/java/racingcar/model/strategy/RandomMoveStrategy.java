package racingcar.model.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    private static final int START_RANGE = 0;
    private static final int END_RANGE = 9;
    private static final int STANDARD_NUMBER = 4;

    @Override
    public boolean isMovable() {
        return Randoms.pickNumberInRange(START_RANGE, END_RANGE) >= STANDARD_NUMBER;
    }
}
