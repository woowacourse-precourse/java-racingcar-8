package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    private static final int MIN_RANDOM_MOVE = 0;
    private static final int MAX_RANDOM_MOVE = 9;
    private static final int MOVE_THRESHOLD = 4;

    @Override
    public boolean shouldMove() {
        int randomValue = Randoms.pickNumberInRange(MIN_RANDOM_MOVE, MAX_RANDOM_MOVE);
        return randomValue >= MOVE_THRESHOLD;
    }
}
