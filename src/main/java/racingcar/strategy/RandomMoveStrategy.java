package racingcar.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {

    private static final int MOVABLE_NUMBER = 4;
    private static final int MIN_NUMBER = 0;
    private static final int MAX_NUMBER = 9;

    @Override
    public boolean canMove() {
        if(Randoms.pickNumberInRange(MIN_NUMBER,MAX_NUMBER)>=MOVABLE_NUMBER){
            return true;
        }
        return false;
    }
}
