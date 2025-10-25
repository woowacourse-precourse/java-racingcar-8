package racingcar.strategy;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class RandomMoveNumberGenerator implements MoveNumberGenerator {
    @Override
    public int generate() {
        return pickNumberInRange(0, 9);
    }
}
