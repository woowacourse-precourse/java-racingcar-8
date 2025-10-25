package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

/**
 * 0-9 사이의 무작위 값을 생성하여 4 이상일 경우 true를 반환하는 이동 전략입니다.
 */
public class RandomMoveStrategy implements MoveStrategy {
    private static final int MOVE_CONDITION = 4;
    private static final int MIN_RANDOM_NUMBER = 0;
    private static final int MAX_RANDOM_NUMBER = 9;

    @Override
    public boolean isMovable() {
        int randomNumber = Randoms.pickNumberInRange(MIN_RANDOM_NUMBER, MAX_RANDOM_NUMBER);
        return randomNumber >= MOVE_CONDITION;
    }

}
