package racingcar.domain.number;

import camp.nextstep.edu.missionutils.Randoms;

public class MoveNumberGenerator implements NumberGenerator {

    @Override
    public int generateNumber() {
        return Randoms.pickNumberInRange(4, 9);
    }
}
