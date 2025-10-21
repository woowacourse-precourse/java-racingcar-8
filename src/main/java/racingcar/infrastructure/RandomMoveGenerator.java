package racingcar.infrastructure;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.application.port.outbound.MoveGenerator;

public class RandomMoveGenerator implements MoveGenerator {
    @Override
    public int generate() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
