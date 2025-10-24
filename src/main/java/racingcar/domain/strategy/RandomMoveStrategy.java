package racingcar.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    
    private static final int MOVE_THRESHOLD = 4;
    private static final int MIN_RANDOM = 0;
    private static final int MAX_RANDOM = 9;
    
    @Override
    public boolean canMove() {
        int randomValue = Randoms.pickNumberInRange(MIN_RANDOM, MAX_RANDOM);
        return randomValue >= MOVE_THRESHOLD;
    }
}