package racingcar.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;

/**
 * 0~9 중 4 이상일 때 전진
 */
public class RandomMoveStrategy implements MoveStrategy {

    private static final int THRESHOLD = 4;

    @Override
    public boolean canMove() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        return randomNumber >= THRESHOLD;
    }
}
