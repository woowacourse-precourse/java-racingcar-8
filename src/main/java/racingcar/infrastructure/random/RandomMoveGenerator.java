package racingcar.infrastructure.random;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.application.port.outbound.MoveGenerator;

public class RandomMoveGenerator implements MoveGenerator {
    private static int MIN_VALUE = 0;
    private static int MAX_VALUE = 9;
    @Override
    public int generate() {
        return Randoms.pickNumberInRange(MIN_VALUE, MAX_VALUE);
    }
}
