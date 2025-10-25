package racingcar.infrastructure;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.MoveStrategy;

public class RandomMoveStrategy implements MoveStrategy {
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;

    @Override
    public int generateRandomValue() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }
}
