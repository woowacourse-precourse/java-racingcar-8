package racingcar.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy {
    private static final int MIN_MOVE_STRATEGY_NUMBER = 0;
    private static final int MAX_MOVE_STRATEGY_NUMBER = 0;

    public int generateRandomNumber() {
        return Randoms.pickNumberInRange(MIN_MOVE_STRATEGY_NUMBER, MAX_MOVE_STRATEGY_NUMBER);
    }
}
